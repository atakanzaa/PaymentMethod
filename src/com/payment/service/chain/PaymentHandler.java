package com.payment.service.chain;

import com.payment.model.PaymentResult;

public abstract class PaymentHandler {
    private PaymentHandler next;

    public PaymentHandler linkWith(PaymentHandler next) {
        this.next = next;
        return next;
    }

    public PaymentResult handle(PaymentContext context) {
        return doHandle(context);
    }

    protected PaymentResult handleNext(PaymentContext context) {
        if (next == null) {
            return PaymentResult.failure("Odeme zinciri tamamlanamadi.");
        }
        return next.handle(context);
    }

    protected abstract PaymentResult doHandle(PaymentContext context);
}
