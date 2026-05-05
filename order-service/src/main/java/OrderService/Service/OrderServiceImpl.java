package OrderService.Service;

import OrderService.Client.ProductServiceClient;
import OrderService.DTOs.CreateOrderRequest;
import OrderService.DTOs.OrderItemRequest;
import OrderService.DTOs.ProductResponse;
import OrderService.Entities.Order;
import OrderService.Entities.OrderItem;
import OrderService.Entities.OrderStatus;
import OrderService.Repository.OrderItemRepository;
import OrderService.Repository.OrderRepository;
import OrderService.kafka.OrderEventProducer;
import ProductCatalogService.Entities.ProductStatus;
import common.events.OrderCreatedEvent;
import common.events.OrderItemEvent;
import common.exception.ConflictException;
import common.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
//order cycle
//CREATED
//CONFIRMED
//PAID
//SHIPPED
//DELIVERED
//CANCELLED

@Service
@RequiredArgsConstructor
@Transactional
public class OrderServiceImpl implements OrderService{

    private final OrderRepository orderRepository;
    private final ProductServiceClient productServiceClient;
    private final OrderEventProducer orderEventProducer;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Order createOrder(UUID userId, CreateOrderRequest request) {
        Order order = Order.builder()
                .userId(userId)
                .currency(request.getCurrency())
                .status(OrderStatus.CREATED)
                .build();

        BigDecimal totalAmount = BigDecimal.ZERO;

        List<OrderItem> items = new ArrayList<>();

        for (OrderItemRequest itemReq : request.getItems()) {

            ProductResponse product =
                    productServiceClient.getProductById(itemReq.getProductId());

            if (!"ACTIVE".equalsIgnoreCase(product.getStatus())) {
                throw new ConflictException("Product inactive");
            }

            if (product.getStockQuantity() < itemReq.getQuantity()) {
                throw new ConflictException("Insufficient stock");
            }

            BigDecimal itemTotal =
                    product.getPrice()
                            .multiply(BigDecimal.valueOf(itemReq.getQuantity()));

            totalAmount = totalAmount.add(itemTotal);

            OrderItem item = OrderItem.builder()
                    .productId(product.getId())
                    .quantity(itemReq.getQuantity())
                    .price(product.getPrice())
                    .build();

            item.setOrder(order);
            items.add(item);
        }

        order.setTotalAmount(totalAmount);
        order.setItems(items);
        Order savedOrder = orderRepository.save(order);
        for (OrderItem item : savedOrder.getItems()) {
            List<OrderItemEvent> eventItems = savedOrder.getItems()
                    .stream()
                    .map(i -> OrderItemEvent.builder()
                            .productId(i.getProductId())
                            .quantity(i.getQuantity())
                            .build())
                    .toList();

            OrderCreatedEvent event = OrderCreatedEvent.builder()
                    .orderId(savedOrder.getId())
                    .userId(savedOrder.getUserId())
                    .items(eventItems)
                    .build();

            orderEventProducer.publishOrderCreated(event);
        }

        return savedOrder;
    }

    @Override
    @Transactional(readOnly = true)
    public Order getOrderById(UUID orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new NotFoundException("Order Not Found"));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Order> getUserOrders(UUID userId, Pageable pageable) {
        return orderRepository.findByUserId(userId,pageable);
    }

    @Override
    @Transactional
    public void cancelOrder(UUID orderId) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new NotFoundException("Order Not Found"));

        if(order.getStatus() == OrderStatus.DELIVERED ||
        order.getStatus() == OrderStatus.SHIPPED){
            throw new IllegalStateException("Cannot cancel shipped or delivered order");
        }

        order.setStatus(OrderStatus.CANCELLED);
        orderRepository.save(order);

    }

    private void validateStatusChange(OrderStatus current, OrderStatus next){
        if(current == OrderStatus.CANCELLED){
            throw new IllegalStateException("Cancelled order cannot be updated");
        }

        if(current == OrderStatus.DELIVERED){
            throw new IllegalStateException("Delivered Order cannot be updated");
        }
        if(current == OrderStatus.CREATED && next != OrderStatus.CONFIRMED){
            throw new IllegalStateException("Order must be confirmed first");
        }
        if(current == OrderStatus.CONFIRMED && next != OrderStatus.PAID){
            throw new IllegalStateException("Order must be paid next");
        }
        if(current == OrderStatus.PAID && next != OrderStatus.SHIPPED){
            throw new IllegalStateException("Order must be shipped next");
        }
    }

    @Override
    @Transactional
    public void confirmOrder(UUID orderId){
        Order order = orderRepository.findById(orderId)
                .orElseThrow(()->new NotFoundException("Order not found"));

        validateStatusChange(order.getStatus(), OrderStatus.CONFIRMED);

        order.setStatus(OrderStatus.CONFIRMED);
        orderRepository.save(order);
    }

    @Transactional
    public void markOrderPaid(UUID orderId) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new NotFoundException("Order not found"));

        validateStatusChange(order.getStatus(), OrderStatus.PAID);

        order.setStatus(OrderStatus.PAID);
        orderRepository.save(order);
    }

}
