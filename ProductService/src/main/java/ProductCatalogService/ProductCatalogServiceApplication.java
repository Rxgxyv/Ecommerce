package ProductCatalogService;

import ProductCatalogService.Entities.Product;
import ProductCatalogService.Entities.ProductStatus;
import ProductCatalogService.Repo.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.math.BigDecimal;
import java.util.UUID;

@SpringBootApplication
public class ProductCatalogServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProductCatalogServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner loadData(ProductRepository repo) {
        return args -> {
            repo.save(
                    Product.builder()
                            .id(UUID.randomUUID()) // since you removed @GeneratedValue
                            .name("iPhone")
                            .description("Latest model")
                            .price(new BigDecimal("1000"))
                            .currency("USD")
                            .status(ProductStatus.ACTIVE)
                            .stockQuantity(50)
                            .categoryId(UUID.randomUUID())
                            .build());

        };
    }
}