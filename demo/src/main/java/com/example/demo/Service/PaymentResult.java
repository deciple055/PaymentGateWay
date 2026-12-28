package com.example.demo.Service;

import org.springframework.stereotype.Service;


public record PaymentResult(boolean success,String providerReference) {
}
