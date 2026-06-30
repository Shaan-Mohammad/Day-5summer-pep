package com.shaan.hdfcbank.controller;

import com.shaan.hdfcbank.consumer.PaymentConsumer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PaymentBankController {
    @Autowired
    private PaymentConsumer consumer;
    @GetMapping("/payment/hdfc")
    public String getPaymentData(){
        return "Paid through Hdfc bank "+consumer.getPaymentData();
    }
}

