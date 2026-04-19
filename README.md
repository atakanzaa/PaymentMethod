# Payment Method - SOLID, Reflection ve Chain of Responsibility

Terminalde calisan basit bir Java odeme uygulamasi. Mevcut **Kredi Karti** yontemine, kodu degistirmeden yeni bir **PayPal** yontemi eklenerek SOLID prensipleri uygulanmistir. Bu surumde ek olarak:

- **Reflection** ile odeme yontemi saglayicilari config dosyasindan dinamik yuklenir.
- **Chain of Responsibility** ile odeme akisi loglama, dogrulama ve odeme adimlarina ayrilir.

## Dosya Yapisi

```
src/
  com/payment/
    Main.java                      # Terminal arayuzu
    providers/
      PaymentMethodProvider.java
      CreditCardPaymentProvider.java
      PayPalPaymentProvider.java
    model/
      PaymentMethod.java           # Soyutlama (interface)
      PaymentResult.java           # Odeme sonucu (success/failure + mesaj)
    methods/
      CreditCardPayment.java       # Mevcut odeme yontemi
      PayPalPayment.java           # Yeni eklenen odeme yontemi
    service/
      PaymentProcessor.java        # Handler zincirini calistirir
      loader/
        PaymentMethodProviderLoader.java
      chain/
        PaymentContext.java
        PaymentHandler.java
        LoggingHandler.java
        MethodValidationHandler.java
        AmountValidationHandler.java
        PaymentExecutionHandler.java
test/
  com/payment/
    PaymentTests.java              # Basit assertion tabanli testler

payment-providers.config           # Reflection ile yuklenecek provider siniflari
```

## Testler

```bash
javac -d bin $(find src test -name "*.java")
java -cp bin com.payment.PaymentTests
```

Testler JUnit bagimliligi olmadan plain Java ile yazilmistir. OOP kanitini iceren bir test de vardir: `PaymentProcessor` degismeden yeni bir odeme yontemiyle calisir.

## SOLID Uygulamasi

### S - Single Responsibility
Her sinif tek bir sorumluluga sahiptir: odeme yontemleri sadece kendi odeme mantigini, `PaymentProcessor` sadece akisi, `Main` sadece kullanici etkilesimini yonetir.

### O - Open/Closed
Yeni bir odeme yontemi eklemek icin `PaymentMethod` interface'ini implement eden yeni bir sinif, buna karsilik gelen bir `PaymentMethodProvider` ve config dosyasina yeni provider class adi eklemek yeterlidir. `Main` veya `PaymentProcessor` degismez.

### L - Liskov Substitution
`PaymentProcessor.process(...)` `PaymentMethod` soyutlamasi ile calisir; tum somut tipler sozlesmeyi bozmadan yerine gecebilir.

### I - Interface Segregation
`PaymentMethod` arayuzu yalnizca `getName` ve `pay` metotlarini icerir; somut siniflar kullanmayacagi metotlara zorlanmaz.

### D - Dependency Inversion
`PaymentProcessor` somut sinifa degil, `PaymentMethod` soyutlamasina baglidir.

## Reflection

`payment-providers.config` dosyasinda provider class isimleri tutulur. `PaymentMethodProviderLoader`, bu siniflari `Class.forName(...)` ve `getDeclaredConstructor().newInstance()` ile yukler. Boylece `Main` somut provider siniflarini bilmek zorunda kalmaz.

## Chain of Responsibility

Odeme akisi `PaymentProcessor` icinde tek parca halde degil, bir zincir olarak calisir:

1. `LoggingHandler`
2. `MethodValidationHandler`
3. `AmountValidationHandler`
4. `PaymentExecutionHandler`

Bu sayede yeni bir adim eklemek icin mevcut akis bozulmadan yeni bir handler zincire baglanabilir.

## Yeni Yontem Ekleme Ornegi

```java
package com.payment.providers;

import com.payment.methods.ApplePayPayment;
import com.payment.model.PaymentMethod;
import java.util.Scanner;

public class ApplePayPaymentProvider implements PaymentMethodProvider {
    public String getName() { return "Apple Pay"; }

    public PaymentMethod create(Scanner scanner) {
        System.out.print("Cihaz tokeni: ");
        return new ApplePayPayment(scanner.nextLine().trim());
    }
}
```

Sonra `payment-providers.config` dosyasina `com.payment.providers.ApplePayPaymentProvider` satiri eklenir. Baska hicbir dosya degismez.
