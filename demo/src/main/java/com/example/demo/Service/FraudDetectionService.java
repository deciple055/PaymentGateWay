package com.example.demo.Service;

import com.example.demo.Model.Payment;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service
@Component
public class FraudDetectionService {
    // for now no logic
public boolean isSuspicious(Payment pay){
    return false;
}
}
