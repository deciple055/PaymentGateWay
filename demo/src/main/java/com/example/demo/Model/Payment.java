package com.example.demo.Model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "payments")
@Getter
@Setter
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID paymentId;

    private String merchantId;
    private String customerId;

    private BigDecimal amount;
    private String currency;

    @Enumerated(EnumType.STRING)
    private PaymentMethod                                        paymentMethod;

    @Enumerated(EnumType.STRING)
    private PaymentStatus status;

    private String providerReference;

    private Instant createdAt;
    private Instant updatedAt;

//    // Required by JPA
//    protected Payment() {
//    }

    public Payment(
            String merchantId,
            String customerId,
            BigDecimal amount,
            String currency,
            PaymentMethod paymentMethod
    ) {
        this.merchantId = merchantId;
        this.customerId = customerId;
        this.amount = amount;
        this.currency = currency;
        this.paymentMethod = paymentMethod;

        this.status = PaymentStatus.PENDING;
        this.createdAt = Instant.now();
        this.updatedAt = Instant.now();
    }

    public void markSuccessful(String providerReference) {
        this.status = PaymentStatus.SUCCESS;
        this.providerReference = providerReference;
        this.updatedAt = Instant.now();
    }

    public void markFailed() {
        this.status = PaymentStatus.FAILED;
        this.updatedAt = Instant.now();
    }

//    // Generate getters for all fields.
}