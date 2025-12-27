package ngtronghao.spring_micro_ecommerce_app.paymentservice.controller;

import lombok.RequiredArgsConstructor;
import ngtronghao.spring_micro_ecommerce_app.paymentservice.model.dto.PaymentRequest;
import ngtronghao.spring_micro_ecommerce_app.paymentservice.service.PaymentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
class PaymentController {
    private final PaymentService paymentService;

    @PostMapping("/create")
    public ResponseEntity<String> createPayment(
            @RequestBody PaymentRequest request
    ) {
        return ResponseEntity.ok(paymentService.createPayment(request));
    }
}
