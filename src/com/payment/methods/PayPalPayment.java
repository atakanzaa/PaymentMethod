package com.payment.methods;

import com.payment.model.PaymentMethod;
import com.payment.model.PaymentResult;

public class PayPalPayment implements PaymentMethod {
    private final String email;

    public PayPalPayment(String email) {
        this.email = email;
    }

    @Override
    public String getName() {
        return "PayPal";
    }

    @Override
    public PaymentResult pay(double amount) {
        if (email == null || !email.contains("@")) {
            return PaymentResult.failure("Gecersiz PayPal hesabi.");
        }
        return PaymentResult.success(
            email + " hesabindan " + amount + " TL PayPal uzerinden odendi."
        );
    }
}
