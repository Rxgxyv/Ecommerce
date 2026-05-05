package ProductCatalogService.Controller;

import ProductCatalogService.DTO.ProductMapper;
import ProductCatalogService.DTO.ProductResponse;
import ProductCatalogService.Repo.ProductServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductServiceInterface productService;

    @GetMapping
    public Page<ProductResponse> getActiveProducts(Pageable pageable){
        return productService.getActiveProducts(pageable).map(ProductMapper::toResponse);
    }

    @GetMapping("/{id}")
    public ProductResponse getProductById(@PathVariable UUID id) {
        return ProductMapper.toResponse(
                productService.getProductById(id)
        );
    }

    @GetMapping("/search")
    public Page<ProductResponse> searchProducts(
            @RequestParam String keyword,
            Pageable pageable
    ) {
        return productService.searchProducts(keyword, pageable)
                .map(ProductMapper::toResponse);
    }
}
