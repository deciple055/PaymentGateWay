package com.example.demo.dto;

import com.example.demo.Model.PaymentMethod;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record CreatePaymentRequest(
        @NotBlank(message = "merchant Id is required")
        @Size(max = 50, message="merchant Id can have at most length 50")
        String merchantId,
@NotBlank(message="customer Id is required ")
        @Size(max = 50 , message ="max length is 50")
        String customerId,
        @NotNull(message = "amount is required")
        @DecimalMin(value ="0.01",message ="minimum value should be 0.01" )
        @Digits(integer = 9,fraction = 2,message ="amount can have 12 digits till 2 decimal place ")
        BigDecimal amount,

        @NotBlank(message ="currency is required to be specified")
        @Pattern(regexp = "^[A-Z]{3}$",message =" currency should have 3 capital letter of presentation")
        String currency,
    @NotNull(message ="payment method is required")
PaymentMethod method
        ) {
}
