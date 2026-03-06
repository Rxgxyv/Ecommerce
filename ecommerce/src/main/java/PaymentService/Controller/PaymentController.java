package PaymentService.Controller;

import PaymentService.DTO.InitiatePaymentRequest;
import PaymentService.DTO.PaymentResponse;
import PaymentService.Entities.Payment;
import PaymentService.Service.PaymentServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/payments")
public class PaymentController {

    private PaymentServiceImpl paymentService;

    @PostMapping("/initiate")
    public PaymentResponse initiate(@RequestBody InitiatePaymentRequest request){
        return paymentService.initiatePayment(request);
    }

    @PostMapping("/{paymentId}/sucess")
    public void success(@PathVariable UUID paymentId){
        paymentService.handlePaymentSuccess(paymentId);
    }

    @PostMapping("/{paymentId}/failure")
    public void failure(@PathVariable UUID paymentId){
        paymentService.handlePaymentFailure(paymentId);
    }
}


//POST   /api/payments/initiate
//GET    /api/payments/{orderId}
//POST   /api/payments/{paymentId}/success
//POST   /api/payments/{paymentId}/failure