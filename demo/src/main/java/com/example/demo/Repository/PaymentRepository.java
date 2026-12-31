package com.example.demo.Repository;

import com.example.demo.Model.Payment;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.UUID;

public interface PaymentRepository
        extends MongoRepository<Payment, UUID> {

}

