package OrderService.Controller;

import OrderService.DTOs.CreateOrderRequest;
import OrderService.Entities.Order;
import OrderService.Service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    //Create Order
    @PostMapping
    public ResponseEntity<Order> createOrder(
            @RequestHeader("X-USER-ID")UUID userId,
            @RequestBody CreateOrderRequest request){
        Order order = orderService.createOrder(userId,request);

        return ResponseEntity.ok(order);
    }

    //Get Order by ID
    @GetMapping("/{orderId}")
    public ResponseEntity<Order> getOrderById(@PathVariable UUID orderId) {
        return ResponseEntity.ok(orderService.getOrderById(orderId));
    }

    //get Users Order
    public ResponseEntity<Page<Order>> getUserOrders(
            @RequestHeader("X-USER-ID")UUID userId,
            Pageable pageable){
        return ResponseEntity.ok(orderService.getUserOrders(userId,pageable));
    }

    //cancel the order
    @PutMapping("/{orderId}/cancel")
    public ResponseEntity<Void> cancelOrder(@PathVariable UUID orderId){
        orderService.cancelOrder(orderId);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{orderId}/confirm")
    public ResponseEntity<Void> confirmOrder(@PathVariable UUID orderId){
        orderService.confirmOrder(orderId);
        return ResponseEntity.noContent().build();
    }

}
//creating orders
//POST /api/orders
//X-USER-ID: uuid
//Content-Type: application/json
//
//{
//  "currency": "INR",
//  "items": [
//    { "productId": "uuid1", "quantity": 2 },
//    { "productId": "uuid2", "quantity": 1 }
//  ]
//}

//Get users orders
//GET /api/orders?page=0&size=5
//X-USER-ID: uuid

//cancel order
//PUT /api/orders/{orderId}/cancel