package PaymentService.Client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.UUID;

@FeignClient(name = "order-service")
public interface OrderServiceClient {

    @PostMapping("/api/orders/{orderId}/paid")
    void markOrderPaid(@PathVariable UUID orderId);
}
