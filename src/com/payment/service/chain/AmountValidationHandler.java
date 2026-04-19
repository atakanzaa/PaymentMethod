package com.payment.service.chain;

import com.payment.model.PaymentResult;

public class AmountValidationHandler extends PaymentHandler {
    @Override
    protected PaymentResult doHandle(PaymentContext context) {
        if (context.getAmount() <= 0) {
            return PaymentResult.failure("Tutar pozitif olmalidir.");
        }
        return handleNext(context);
    }
}
