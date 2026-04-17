# Payment Method - SOLID Entegrasyon Ornegi

Terminalde calisan basit bir Java odeme uygulamasi. Mevcut **Kredi Karti** yontemine, kodu degistirmeden yeni bir **PayPal** yontemi eklenerek SOLID prensipleri uygulanmistir.

## Dosya Yapisi

```
src/
  com/payment/
    Main.java                      # Terminal arayuzu
    model/
      PaymentMethod.java           # Soyutlama (interface)
    methods/
      CreditCardPayment.java       # Mevcut odeme yontemi
      PayPalPayment.java           # Yeni eklenen odeme yontemi
    service/
      PaymentProcessor.java        # Odeme akisini yoneten sinif
    model/
      PaymentResult.java           # Odeme sonucu (success/failure + mesaj)
test/
  com/payment/
    PaymentTests.java              # Basit assertion tabanli testler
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
Yeni bir odeme yontemi eklemek icin `PaymentMethod` interface'ini implement eden yeni bir sinif yazmak ve `Main` icindeki listeye eklemek yeterlidir. Mevcut siniflarin hicbiri degismez.

### L - Liskov Substitution
`PaymentProcessor.process(...)` `PaymentMethod` soyutlamasi ile calisir; tum somut tipler sozlesmeyi bozmadan yerine gecebilir.

### I - Interface Segregation
`PaymentMethod` arayuzu yalnizca `getName` ve `pay` metotlarini icerir; somut siniflar kullanmayacagi metotlara zorlanmaz.

### D - Dependency Inversion
`PaymentProcessor` somut sinifa degil, `PaymentMethod` soyutlamasina baglidir.

## Yeni Yontem Ekleme Ornegi

```java
package com.payment.methods;

import com.payment.model.PaymentMethod;

public class ApplePayPayment implements PaymentMethod {
    public String getName() { return "Apple Pay"; }
    public boolean pay(double amount) {
        System.out.println("Apple Pay ile " + amount + " TL odendi.");
        return true;
    }
}
```

Sonra `Main` icindeki listeye `methods.add(new ApplePayPayment());` eklenir. Baska hicbir dosya degismez - **OCP** saglanir.
