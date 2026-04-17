package com.payment.methods;

import com.payment.model.PaymentMethod;
import com.payment.model.PaymentResult;

public class CreditCardPayment implements PaymentMethod {
    private final String cardNumber;
    private final String holderName;

    public CreditCardPayment(String cardNumber, String holderName) {
        this.cardNumber = cardNumber;
        this.holderName = holderName;
    }

    @Override
    public String getName() {
        return "Kredi Karti";
    }

    @Override
    public PaymentResult pay(double amount) {
        if (amount <= 0) {
            return PaymentResult.failure("Tutar pozitif olmalidir.");
        }
        String masked = "****-****-****-" + cardNumber.substring(cardNumber.length() - 4);
        return PaymentResult.success(
            holderName + " / " + masked + " ile " + amount + " TL tahsil edildi."
        );
    }
}
