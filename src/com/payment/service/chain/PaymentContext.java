package com.payment.service.chain;

import com.payment.model.PaymentMethod;

public class PaymentContext {
    private final PaymentMethod method;
    private final double amount;

    public PaymentContext(PaymentMethod method, double amount) {
        this.method = method;
        this.amount = amount;
    }

    public PaymentMethod getMethod() {
        return method;
    }

    public double getAmount() {
        return amount;
    }
}
