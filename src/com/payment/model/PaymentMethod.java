package com.payment.model;

public interface PaymentMethod {
    String getName();
    PaymentResult pay(double amount);
}
