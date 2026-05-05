package ProductCatalogService.Controller;

import ProductCatalogService.DTO.ReduceStockRequest;
import ProductCatalogService.Repo.ProductServiceInterface;
import ProductCatalogService.Service.ProductService;
import ProductCatalogService.Service.ProductServiceImpl;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductStockController {
    private final ProductServiceImpl productService;

    @PostMapping("/reduce-stock")
    public void reduceStock(@RequestBody ReduceStockRequest request){
        productService.reduceStock(
                request.getProductId(),
                request.getQuantiy()
        );
    }
}
