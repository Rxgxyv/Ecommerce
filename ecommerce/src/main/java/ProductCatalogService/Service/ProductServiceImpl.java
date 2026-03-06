package ProductCatalogService.Service;

import ProductCatalogService.DTO.CreateProductRequest;
import ProductCatalogService.DTO.UpdateProductRequest;
import ProductCatalogService.Entities.Product;
import ProductCatalogService.Entities.ProductStatus;
import ProductCatalogService.Repo.CategoryRepository;
import ProductCatalogService.Repo.ProductRepository;
import ProductCatalogService.Repo.ProductServiceInterface;
import common.exception.NotFoundException;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;

//import java.awt.print.Pageable;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductServiceImpl implements ProductServiceInterface {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    //ADMIN

    @Override
    public Product createProduct(CreateProductRequest request){

        if(!categoryRepository.existsById(request.getCategoryId())){
            throw new IllegalArgumentException("Category not found");
        }
        Product product = Product.builder().
                name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .currency(request.getCurrency())
                .stockQuantity(request.getStockQuantity())
                .categoryId(request.getCategoryId())
                .status(ProductStatus.ACTIVE)
                .build();

        return productRepository.save(product);
    }

    @Override
    public Product updateProduct(UUID productId, UpdateProductRequest request){
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new NotFoundException("Product Not Found"));

        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setCurrency(request.getCurrency());
        product.setStockQuantity(request.getStockQuantity());
        product.setStatus(request.getStatus());


        return productRepository.save(product);

    }

    @Override
    public void deleteProduct(UUID productID){

        Product product = productRepository.findById(productID)
                .orElseThrow(() -> new IllegalArgumentException("Product Not Found"));

        //soft Delete
        product.setStatus(ProductStatus.INACTIVE);
        productRepository.save(product);
    }

    //PUBLIC

    @Override
    @Transactional(readOnly = true)
    public Page<Product> getActiveProducts(Pageable pageable) {
        return productRepository.findByStatus(ProductStatus.ACTIVE, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Product getProductById(UUID productId) {
        return productRepository.findById(productId)
                .filter(p -> p.getStatus() == ProductStatus.ACTIVE)
                .orElseThrow(() -> new IllegalArgumentException("Product not available"));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Product> searchProducts(String keyword, Pageable pageable) {
        return productRepository.searchByName(keyword, ProductStatus.ACTIVE, pageable);
    }

    @Override
    @Transactional
    public void reduceStock(UUID productId, int quantity) {

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Product not found"));

        if (product.getStatus() != ProductStatus.ACTIVE) {
            throw new IllegalStateException("Product inactive");
        }

        if (product.getStockQuantity() < quantity) {
            throw new IllegalStateException("Insufficient stock");
        }

        product.setStockQuantity(
                product.getStockQuantity() - quantity
        );

        productRepository.save(product);
    }

}
