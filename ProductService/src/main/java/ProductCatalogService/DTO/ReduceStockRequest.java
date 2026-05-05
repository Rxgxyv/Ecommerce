package ProductCatalogService.DTO;

import lombok.Data;

import java.util.UUID;

@Data
public class ReduceStockRequest {
    private UUID productId;
    private int quantiy;
}
