package com.payment.service.chain;

import com.payment.model.PaymentResult;

public class PaymentExecutionHandler extends PaymentHandler {
    @Override
    protected PaymentResult doHandle(PaymentContext context) {
        return context.getMethod().pay(context.getAmount());
    }
}
