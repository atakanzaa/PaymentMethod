package com.payment.service.chain;

import com.payment.model.PaymentResult;

public class LoggingHandler extends PaymentHandler {
    @Override
    protected PaymentResult doHandle(PaymentContext context) {
        System.out.println("--- Odeme Basliyor ---");
        System.out.println("Yontem: " + (context.getMethod() == null ? "Bilinmiyor" : context.getMethod().getName()));

        PaymentResult result = handleNext(context);

        System.out.println((result.isSuccess() ? "[OK] " : "[HATA] ") + result.getMessage());
        System.out.println("----------------------");
        return result;
    }
}
