package com.payment.providers;

import com.payment.methods.PayPalPayment;
import com.payment.model.PaymentMethod;

import java.util.Scanner;

public class PayPalPaymentProvider implements PaymentMethodProvider {
    @Override
    public String getName() {
        return "PayPal";
    }

    @Override
    public PaymentMethod create(Scanner scanner) {
        System.out.print("PayPal email: ");
        String email = scanner.nextLine().trim();
        return new PayPalPayment(email);
    }
}
