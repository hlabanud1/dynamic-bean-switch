package com.javatechie.controller;

import com.javatechie.dto.PaymentRequest;
import com.javatechie.service.PaymentService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/payment/v2")
public class PaymentControllerV2 {
    private final Map<String, PaymentService> paymentServiceMap;
    public PaymentControllerV2(Map<String, PaymentService> paymentServiceMap) {
        this.paymentServiceMap = paymentServiceMap;
    }

    // key                      value
    // paypal - PaypalPaymentService
    // razorpay - RazorpayPaymentService
    // stripe - StripePaymentService
    @PostMapping("/pay/v2")
    public String pay(@RequestBody PaymentRequest paymentRequest) {

        String paymentType = paymentRequest.getPaymentType();

        PaymentService service = paymentServiceMap.get(paymentType);

        if (service == null) {
            throw new IllegalArgumentException("Unsupported payment mode: " + paymentType);
        }

        return service.pay(
                paymentRequest.getAmount(),
                paymentType,
                paymentRequest.getSender(),
                paymentRequest.getReceiver()
        );
    }
}
