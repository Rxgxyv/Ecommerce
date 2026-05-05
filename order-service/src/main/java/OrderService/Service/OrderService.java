package OrderService.Service;

import OrderService.DTOs.CreateOrderRequest;
import OrderService.Entities.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface OrderService  {

        Order createOrder(UUID userId, CreateOrderRequest request);
        Order getOrderById(UUID orderId);
        Page<Order> getUserOrders(UUID userId, Pageable pageable);
        void cancelOrder(UUID orderId);
        void confirmOrder(UUID orderId);
}
