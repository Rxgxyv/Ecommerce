package OrderService.Client;

import OrderService.DTOs.ProductResponse;
import ProductCatalogService.DTO.ReduceStockRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class ProductServiceClient{
    private final RestTemplate restTemplate;

    private static final String PRODUCT_SERVICE_URL =
            "http://PRODUCT-CATALOG-SERVICE/api/products/";

    public ProductResponse getProductById(UUID productId){
        return restTemplate.getForObject(PRODUCT_SERVICE_URL + productId , ProductResponse.class);
    }

    public void reduceStock(UUID productId, int quantity) {

        ReduceStockRequest request = new ReduceStockRequest();
        request.setProductId(productId);
        request.setQuantiy(quantity);

        restTemplate.put(
                PRODUCT_SERVICE_URL + "reduce-stock",
                request
        );
    }
}
