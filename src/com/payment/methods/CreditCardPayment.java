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
        if (holderName == null || holderName.trim().isEmpty()) {
            return PaymentResult.failure("Kart sahibi adi bos olamaz.");
        }

        String normalizedCardNumber = cardNumber == null ? "" : cardNumber.replaceAll("\\s+", "");
        if (!normalizedCardNumber.matches("\\d{16}")) {
            return PaymentResult.failure("Kart numarasi 16 haneli olmalidir.");
        }

        String masked = "****-****-****-" + normalizedCardNumber.substring(normalizedCardNumber.length() - 4);
        return PaymentResult.success(
            holderName + " / " + masked + " ile " + amount + " TL tahsil edildi."
        );
    }
}
