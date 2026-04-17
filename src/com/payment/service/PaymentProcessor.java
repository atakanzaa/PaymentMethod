package com.payment.service;

import com.payment.model.PaymentMethod;
import com.payment.model.PaymentResult;

public class PaymentProcessor {
    public PaymentResult process(PaymentMethod method, double amount) {
        System.out.println("--- Odeme Basliyor ---");
        System.out.println("Yontem: " + method.getName());
        PaymentResult result = method.pay(amount);
        System.out.println((result.isSuccess() ? "[OK] " : "[HATA] ") + result.getMessage());
        System.out.println("----------------------");
        return result;
    }
}
