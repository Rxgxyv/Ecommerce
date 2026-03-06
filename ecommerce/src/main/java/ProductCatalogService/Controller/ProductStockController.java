package ProductCatalogService.Controller;

import ProductCatalogService.DTO.ReduceStockRequest;
import ProductCatalogService.Repo.ProductServiceInterface;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductStockController {
    private final ProductServiceInterface productServiceInterface;
    private final ReduceStockRequest reduceStock;

    @PutMapping("/reduce-stock")
    public ResponseEntity<Void> reduceStock(
            @RequestBody ReduceStockRequest request){
        productServiceInterface.reduceStock(request.getProductId(),
                request.getQuantiy());
        return ResponseEntity.noContent().build();
    }
}
