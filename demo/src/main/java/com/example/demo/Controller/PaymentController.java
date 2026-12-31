package com.example.demo.Controller;

import com.example.demo.Service.PaymentService;
import com.example.demo.dto.CreatePaymentRequest;
import com.example.demo.dto.PaymentResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/payment")
public class PaymentController {
@Autowired
   private PaymentService ps;
@PostMapping
    public ResponseEntity<PaymentResponse> createPayment(@Valid @RequestBody CreatePaymentRequest req){
PaymentResponse pr=ps.createPayment(req);
return ResponseEntity.status(HttpStatus.CREATED).body(pr);
}

    @GetMapping("/{paymentId}")
    public ResponseEntity<PaymentResponse> getPayment(@PathVariable UUID paymentId) {
        return ResponseEntity.ok(ps.getPayment(paymentId));
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<PaymentResponse>> getAllPayments() {
        return ResponseEntity.ok(ps.getAllPayments());
    }
}
