package ProductCatalogService.Repo;

import ProductCatalogService.Entities.Product;
import ProductCatalogService.Entities.ProductStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface ProductRepository extends JpaRepository<Product, UUID> {

    Page<Product> findByStatus(
            ProductStatus status,
            Pageable pageable
    );

    Page<Product> findByCategoryIdAndStatus(
            UUID categoryId,
            ProductStatus status,
            Pageable pageable
    );

    @Query("""
    SELECT p FROM Product p
    WHERE p.status = :status
    AND LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%'))
""")
    Page<Product> searchByName(
            @Param("keyword") String keyword,
            @Param("status") ProductStatus status,
            Pageable pageable
    );
}
