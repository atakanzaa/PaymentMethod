package com.payment.service.chain;

import com.payment.model.PaymentResult;

public class MethodValidationHandler extends PaymentHandler {
    @Override
    protected PaymentResult doHandle(PaymentContext context) {
        if (context.getMethod() == null) {
            return PaymentResult.failure("Odeme yontemi secilmedi.");
        }
        return handleNext(context);
    }
}
