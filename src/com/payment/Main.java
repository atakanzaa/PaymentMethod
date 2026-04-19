package com.payment;

import com.payment.model.PaymentMethod;
import com.payment.providers.PaymentMethodProvider;
import com.payment.service.loader.PaymentMethodProviderLoader;
import com.payment.service.PaymentProcessor;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        PaymentProcessor processor = new PaymentProcessor();
        PaymentMethodProviderLoader providerLoader = new PaymentMethodProviderLoader("payment-providers.config");
        List<PaymentMethodProvider> providers;

        try {
            providers = providerLoader.load();
        } catch (RuntimeException e) {
            System.out.println("Odeme yontemleri yuklenemedi: " + e.getMessage());
            return;
        }

        if (providers.isEmpty()) {
            System.out.println("Kullanilabilir odeme yontemi bulunamadi.");
            return;
        }

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Odeme Ekrani ===");
            for (int i = 0; i < providers.size(); i++) {
                System.out.println((i + 1) + ") " + providers.get(i).getName());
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
            if (choice < 1 || choice > providers.size()) {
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

            PaymentMethod method = providers.get(choice - 1).create(scanner);
            processor.process(method, amount);
        }

        scanner.close();
    }
}
