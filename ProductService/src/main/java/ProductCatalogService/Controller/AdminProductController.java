package ProductCatalogService.Controller;

import ProductCatalogService.DTO.CreateProductRequest;
import ProductCatalogService.DTO.ProductMapper;
import ProductCatalogService.DTO.ProductResponse;
import ProductCatalogService.DTO.UpdateProductRequest;
import ProductCatalogService.Repo.ProductServiceInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/admin/products")
@RequiredArgsConstructor

public class AdminProductController {
    private final ProductServiceInterface productService;

    @PostMapping
    public ProductResponse createProduct(
            @RequestHeader("X-User-Role") String role,
            @RequestBody CreateProductRequest request
            ){
        validateAdmin(role);
        return ProductMapper.toResponse(productService.createProduct(request));
    }

    @PutMapping("/{id}")
    public ProductResponse updateProduct(
            @RequestHeader("X-User-Role") String role,
            @PathVariable UUID id,
            @RequestBody UpdateProductRequest request
            ){
        validateAdmin(role);
        return ProductMapper.toResponse(productService.updateProduct(id, request));
    }

    @DeleteMapping("/{id}")
    public void deleteProduct(
            @RequestHeader("X-User-Role") String role,
            @PathVariable UUID id
    ){
        validateAdmin(role);
        productService.deleteProduct(id);
    }
    private void validateAdmin(String role){
        if (!"ADMIN".equalsIgnoreCase(role)){
            throw new SecurityException("Admin access required");
        }
    }
}
