package PaymentService.Service;

import OrderService.Client.OrderServiceClient;
import PaymentService.DTO.InitiatePaymentRequest;
import PaymentService.DTO.PaymentResponse;
import PaymentService.Entities.Payment;
import PaymentService.Entities.PaymentStatus;
import PaymentService.Repository.PaymentRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class PaymentServiceImpl implements PaymentService{

    private final PaymentRepository paymentRepository;
    private final OrderServiceClient orderServiceClient;

    @Override
    public PaymentResponse  initiatePayment(InitiatePaymentRequest request) {

        Payment payment = Payment.builder()
                .orderId(request.getOrderId())
                .userId(request.getUserId())
                .amount(request.getAmount())
                .currency(request.getCurrency())
                .status(PaymentStatus.INITIATED)
                .provider("MOCK") // for now
                .createdAt(LocalDateTime.now())
                .build();
        Payment saved = paymentRepository.save(payment);

        return PaymentResponse.builder()
                .paymentId(saved.getId())
                .status(saved.getStatus().name())
                .build();
    }


    @Override
    public void handlePaymentSuccess(UUID paymentId) {

        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new IllegalArgumentException("Payment not found"));

        payment.setStatus(PaymentStatus.SUCCESS);
        paymentRepository.save(payment);

        // 🔥 Notify Order Service
        orderServiceClient.markOrderPaid(payment.getOrderId());
    }

    @Override
    public void handlePaymentFailure(UUID paymentId) {

        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new IllegalArgumentException("Payment not found"));

        payment.setStatus(PaymentStatus.FAILED);
        paymentRepository.save(payment);
    }

}
