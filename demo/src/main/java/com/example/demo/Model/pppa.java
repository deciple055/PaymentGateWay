//package com.example.demo.Model;
//
//import java.math.BigDecimal;
//import java.time.Instant;
//import java.util.UUID;
//
//public record  Payment(
//        UUID id, String merchantId, String customerId , BigDecimal amount, String currency, PaymentMethod paymentmethod , PaymentStatus paymentstatus, String providerReference ,
//        Instant createdAt , Instant updatedAt) {
//public Payment result(PaymentStatus paystatus ,String newproviderReference){
//    return new Payment(
//id, merchantId ,customerId ,amount , currency, paymentmethod,paystatus,newproviderReference,createdAt,Instant.now());
//
//}
//}
