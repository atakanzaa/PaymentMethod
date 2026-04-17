package com.payment;

import com.payment.methods.CreditCardPayment;
import com.payment.methods.PayPalPayment;
import com.payment.model.PaymentMethod;
import com.payment.service.PaymentProcessor;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<PaymentMethod> methods = new ArrayList<>();
        methods.add(new CreditCardPayment("1234567812345678", "Atakan Yel"));
        methods.add(new PayPalPayment("atakan@example.com"));

        PaymentProcessor processor = new PaymentProcessor();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Odeme Ekrani ===");
            for (int i = 0; i < methods.size(); i++) {
                System.out.println((i + 1) + ") " + methods.get(i).getName());
            }
            System.out.println("0) Cikis");
            System.out.print("Secim: ");

            String line = scanner.nextLine().trim();
            int choice;
            try {
                choice = Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Gecersiz secim.");
                continue;
            }

            if (choice == 0) {
                System.out.println("Cikis yapiliyor.");
                break;
            }
            if (choice < 1 || choice > methods.size()) {
                System.out.println("Gecersiz secim.");
                continue;
            }

            System.out.print("Tutar: ");
            double amount;
            try {
                amount = Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Gecersiz tutar.");
                continue;
            }

            processor.process(methods.get(choice - 1), amount);
        }

        scanner.close();
    }
}
