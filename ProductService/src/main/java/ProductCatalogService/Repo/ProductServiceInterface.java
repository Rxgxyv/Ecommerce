package ProductCatalogService.Repo;

import ProductCatalogService.DTO.CreateProductRequest;
import ProductCatalogService.DTO.UpdateProductRequest;
import ProductCatalogService.Entities.Product;
//import org.hibernate.query.Page;
import org.springframework.data.domain.Page;
//import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

//import java.awt.print.Pageable;
import java.util.UUID;

public interface ProductServiceInterface {
    //Admin Operations

    Product createProduct(CreateProductRequest request);
    Product getProductById(UUID productId);
    Product updateProduct(UUID productId, UpdateProductRequest request);
    void deleteProduct(UUID productId);


    //Public Operations

    Page<Product> getActiveProducts(Pageable pageable);
    Page<Product> searchProducts(String keyword, Pageable pageable);

    void reduceStock(UUID productId, int quantity);

}
