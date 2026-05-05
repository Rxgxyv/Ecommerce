package OrderService.Client;

import OrderService.DTOs.ProductResponse;
import ProductCatalogService.DTO.ReduceStockRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@FeignClient(name = "product-catalog-service")
public interface ProductClient {

    @GetMapping("/api/products/{productId}")
    ProductResponse getProductById(@PathVariable UUID productId);

    @PutMapping("/api/products/{id}/reduce-stock")
    void reduceStock(@PathVariable UUID id, @RequestParam int quantity);
}