package com.example.demo.Service;

import com.example.demo.Model.Payment;
import org.springframework.stereotype.Service;

import java.util.UUID;
@Service
public class MockPaymentProcessor implements  PaymentProcess{
    @Override
    public PaymentResult payProcess(Payment pay){
String providerRef= "Refernce Id"+ UUID.randomUUID();
        System.out.println("processing payment of "+pay.getAmount()+" "+pay.getCurrency()+" Using "+pay.getPaymentMethod());
return new PaymentResult(true,providerRef);
    }
}
