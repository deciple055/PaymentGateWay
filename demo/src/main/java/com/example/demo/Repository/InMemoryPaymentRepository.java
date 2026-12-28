//package com.example.demo.Repository;
//
//import com.example.demo.Model.Payment;
//import org.springframework.stereotype.Repository;
//
//import java.util.List;
//import java.util.Optional;
//import java.util.UUID;
//import java.util.concurrent.ConcurrentHashMap;
//@Repository
//public class InMemoryPaymentRepository implements PaymentRepository{
//private final ConcurrentHashMap<UUID ,Payment> pay =new ConcurrentHashMap<>();
//    @Override
//    public Payment save(Payment payment) {
// pay.put(payment.id(),payment);
// return payment;
//    }
//
//    @Override
//    public Optional<Payment> findById(UUID paymentId) {
//      return Optional.ofNullable(pay.get(paymentId));
//    }
//
//    @Override
//    public List<Payment> findAll() {
//    return pay.values().stream()
//            .sorted()
//            .toList();
//    }
//}
