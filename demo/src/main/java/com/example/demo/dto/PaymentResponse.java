package com.example.demo.dto;


import com.example.demo.Model.Payment;
import com.example.demo.Model.PaymentMethod;
import com.example.demo.Model.PaymentStatus;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;
public record PaymentResponse(
        UUID paymentId,
        String merchantId,
        String customerId,
        BigDecimal amount,
        String currency,
        PaymentMethod paymentMethod,
        PaymentStatus status,
        String providerReference,
        Instant createdAt,
        Instant updatedAt
) {

    public static PaymentResponse from(Payment payment) {

        return new PaymentResponse(
                payment.getPaymentId(),
                payment.getMerchantId(),
                payment.getCustomerId(),
                payment.getAmount(),
                payment.getCurrency(),
                payment.getPaymentMethod(),
                payment.getStatus(),
                payment.getProviderReference(),
                payment.getCreatedAt(),
                payment.getUpdatedAt()
        );
    }
}