package PaymentService.DTO;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@Builder
public class PaymentResponse {

    private UUID paymentId;
    private String status;
}
