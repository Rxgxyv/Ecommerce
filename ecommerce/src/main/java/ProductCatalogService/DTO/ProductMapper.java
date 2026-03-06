package ProductCatalogService.DTO;

import ProductCatalogService.Entities.Product;
import lombok.Builder;
import lombok.Data;
@Data
@Builder

public class ProductMapper {
    public static ProductResponse toResponse(Product product){
        return ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .currency(product.getCurrency())
                .stockQuantity(product.getStockQuantity())
                .status(product.getStatus())
                .categoryId(product.getCategoryId())
                .build();
    }
}
