package PaymentService.DTO;

import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Data
public class InitiatePaymentRequest {

    // 🔗 which order this payment is for
    private UUID orderId;

    // 👤 who is paying
    private UUID userId;

    // 💰 how much to pay
    private BigDecimal amount;

    // 💱 currency (INR, USD, etc.)
    private String currency;
}