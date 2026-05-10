package com.payment_service.service;

import com.payment_service.config.OrderClient;
import com.payment_service.dto.PaymentRequest;
import com.payment_service.dto.PaymentResponse;
import com.payment_service.entity.Payment;
import com.payment_service.repository.PaymentRepository;
import com.stripe.model.PaymentIntent;
import com.stripe.param.PaymentIntentCreateParams;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final OrderClient orderClient;

    public PaymentService(PaymentRepository paymentRepository,
                          OrderClient orderClient) {
        this.paymentRepository = paymentRepository;
        this.orderClient = orderClient;
    }

    public PaymentResponse createPayment(PaymentRequest request) {

        try {
            Map<String, String> metadata = new HashMap<>();
            metadata.put("orderId", request.getOrderId().toString());

            PaymentIntentCreateParams params =
                    PaymentIntentCreateParams.builder()
                            .setAmount(request.getAmount().multiply(new BigDecimal("100")).longValue())
                            .setCurrency("inr")
                            .putAllMetadata(metadata)
                            .build();

            PaymentIntent intent = PaymentIntent.create(params);

            // ✅ Save in DB
            Payment payment = new Payment();
            payment.setOrderId(request.getOrderId());
            payment.setStripePaymentIntentId(intent.getId());
            payment.setAmount(request.getAmount());
            payment.setStatus("CREATED");

            paymentRepository.save(payment);

            return new PaymentResponse(
                    intent.getClientSecret(),
                    intent.getStatus()
            );

        } catch (Exception e) {
            throw new RuntimeException("Payment creation failed: " + e.getMessage());
        }
    }
}