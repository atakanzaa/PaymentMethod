package com.payment;

import com.payment.methods.CreditCardPayment;
import com.payment.methods.PayPalPayment;
import com.payment.model.PaymentMethod;
import com.payment.model.PaymentResult;
import com.payment.providers.PaymentMethodProvider;
import com.payment.service.PaymentProcessor;
import com.payment.service.loader.PaymentMethodProviderLoader;

import java.util.List;

public class PaymentTests {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        testCreditCardSuccess();
        testCreditCardInvalidCardNumber();
        testPayPalSuccess();
        testPayPalInvalidEmail();
        testProcessorRejectsInvalidAmount();
        testProcessorReturnsSameResult();
        testReflectionLoadsProviders();
        testNewMethodWithoutChangingProcessor();

        System.out.println();
        System.out.println("Sonuc: " + passed + " gecti, " + failed + " kaldi.");
        if (failed > 0) System.exit(1);
    }

    static void testCreditCardSuccess() {
        PaymentResult r = new CreditCardPayment("1234567812345678", "Atakan").pay(100.0);
        assertTrue("CreditCard basarili odeme", r.isSuccess());
        assertTrue("Mesaj son 4 hane icermeli", r.getMessage().contains("5678"));
    }

    static void testCreditCardInvalidCardNumber() {
        PaymentResult r = new CreditCardPayment("123", "Atakan").pay(100.0);
        assertTrue("Gecersiz kart reddedilmeli", !r.isSuccess());
    }

    static void testPayPalSuccess() {
        PaymentResult r = new PayPalPayment("a@b.com").pay(50);
        assertTrue("PayPal basarili odeme", r.isSuccess());
    }

    static void testPayPalInvalidEmail() {
        PaymentResult r = new PayPalPayment("gecersiz").pay(50);
        assertTrue("Gecersiz email reddedilmeli", !r.isSuccess());
    }

    static void testProcessorRejectsInvalidAmount() {
        PaymentProcessor p = new PaymentProcessor();
        PaymentResult r = p.process(new CreditCardPayment("1234567812345678", "Atakan"), 0);
        assertTrue("Sifir tutar zincirde reddedilmeli", !r.isSuccess());
    }

    static void testProcessorReturnsSameResult() {
        PaymentProcessor p = new PaymentProcessor();
        PaymentResult r = p.process(new PayPalPayment("a@b.com"), 25);
        assertTrue("Processor sonucu geri dondurmeli", r.isSuccess());
    }

    static void testReflectionLoadsProviders() {
        PaymentMethodProviderLoader loader = new PaymentMethodProviderLoader("payment-providers.config");
        List<PaymentMethodProvider> providers = loader.load();

        assertTrue("Reflection ile iki provider yuklenmeli", providers.size() == 2);
        assertTrue("Ilk provider kredi karti olmali", "Kredi Karti".equals(providers.get(0).getName()));
        assertTrue("Ikinci provider PayPal olmali", "PayPal".equals(providers.get(1).getName()));
    }

    // OOP kaniti: Processor'u hic degistirmeden yeni bir yontemle calisabiliyor.
    static void testNewMethodWithoutChangingProcessor() {
        PaymentMethod applePay = new PaymentMethod() {
            public String getName() { return "Apple Pay"; }
            public PaymentResult pay(double amount) {
                return PaymentResult.success("Apple Pay ile " + amount + " TL odendi.");
            }
        };
        PaymentResult r = new PaymentProcessor().process(applePay, 10);
        assertTrue("Yeni yontem processor degismeden calismali", r.isSuccess());
    }

    static void assertTrue(String name, boolean cond) {
        if (cond) {
            passed++;
            System.out.println("  [PASS] " + name);
        } else {
            failed++;
            System.out.println("  [FAIL] " + name);
        }
    }
}
