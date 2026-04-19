package com.payment.providers;

import com.payment.methods.CreditCardPayment;
import com.payment.model.PaymentMethod;

import java.util.Scanner;

public class CreditCardPaymentProvider implements PaymentMethodProvider {
    @Override
    public String getName() {
        return "Kredi Karti";
    }

    @Override
    public PaymentMethod create(Scanner scanner) {
        System.out.print("Kart numarasi: ");
        String cardNumber = scanner.nextLine().trim();

        System.out.print("Kart sahibi: ");
        String holderName = scanner.nextLine().trim();

        return new CreditCardPayment(cardNumber, holderName);
    }
}
