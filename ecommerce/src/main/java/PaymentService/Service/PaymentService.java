package PaymentService.Service;

import PaymentService.DTO.InitiatePaymentRequest;
import PaymentService.DTO.PaymentResponse;
import PaymentService.Entities.Payment;

import java.util.UUID;

public interface PaymentService {


    PaymentResponse initiatePayment(InitiatePaymentRequest request);


    void handlePaymentSuccess(UUID paymentId);

    void handlePaymentFailure(UUID paymentId);
}
