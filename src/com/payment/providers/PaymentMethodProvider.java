package com.payment.providers;

import com.payment.model.PaymentMethod;

import java.util.Scanner;

public interface PaymentMethodProvider {
    String getName();

    PaymentMethod create(Scanner scanner);
}
