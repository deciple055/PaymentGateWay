package com.example.demo.Service;

import com.example.demo.Model.Payment;
import com.example.demo.Model.PaymentStatus;
import com.example.demo.Repository.PaymentRepository;
import com.example.demo.dto.CreatePaymentRequest;
import com.example.demo.dto.PaymentResponse;
import com.example.demo.exception.PaymentNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;
@Service
@Component
public class PaymentService {
    @Autowired
    private  PaymentRepository payrepo;
    @Autowired
    private  PaymentProcess processor;


    public PaymentResponse createPayment(
            CreatePaymentRequest request
    ) {

        Payment payment = new Payment(
                request.merchantId(),
                request.customerId(),
                request.amount(),
                request.currency(),
                request.method()

        );

        // Save initial PENDING payment
        payment = payrepo.save(payment);

        // Process using mock provider
        PaymentResult result =
                processor.payProcess(payment);

        if (result.success()) {
            payment.markSuccessful(result.providerReference());
        } else {
            payment.markFailed();
        }

        // Save updated payment
        Payment savedPayment = payrepo.save(payment);

        return PaymentResponse.from(savedPayment);
    }


    public PaymentResponse getPayment(UUID id) {

        Payment payment = payrepo.findById(id)
                .orElseThrow(() -> new PaymentNotFoundException("Payment not found: " + id ));

        return PaymentResponse.from(payment);
    }


    public List<PaymentResponse> getAllPayments() {

        return payrepo.findAll()
                .stream()
                .map(PaymentResponse::from)
                .toList();
    }
}
//
//@Service
//@Component
//
//public class PaymentService {
//    @Autowired
//    private  PaymentRepository payrepo;
//    @Autowired
//    private FraudDetectionService detectfraud;
//    @Autowired
//    private MockPaymentProcessor process;
//
//    @Autowired
//    private PaymentProcess paypr;
//public PaymentResponse createPayment(CreatePaymentRequest request){
//Instant now = Instant.now();
//
//Payment pay=new Payment(
//        UUID.randomUUID(),
//        request.merchantId(),
//        request.customerId(),
//        request.amount(),
//        request.currency(),
//        request.method(),
//        PaymentStatus.PENDING,
//        null,
//        now,
//        now
//);
//payrepo.save(pay);
//if(detectfraud.isSuspicious((pay))){
//    Payment failedpayment=pay.result(PaymentStatus.FAILED,null);
//    payrepo.save(failedpayment);
//    return PaymentResponse.from(pay);
//}
//PaymentResult result=paypr.payProcess(pay);
//PaymentStatus finalstatus=result.success()?PaymentStatus.SUCCESS:PaymentStatus.FAILED;
//Payment completedPayment =pay.result(finalstatus,result.providerReference());
//payrepo.save(completedPayment);
//return PaymentResponse.from(pay);
//}
//    public PaymentResponse getPayment(UUID paymentId) {
//        Payment payment = payrepo.findById(paymentId)
//                .orElseThrow(() -> new PaymentNotFoundException(paymentId));
//        return PaymentResponse.from(payment);
//    }
//
//    public List<PaymentResponse> getAllPayments() {
//        return payrepo.findAll().stream()
//                .map(PaymentResponse::from)
//                .toList();
//    }
//}
