package com.payment.service;

import com.payment.model.PaymentMethod;
import com.payment.service.chain.AmountValidationHandler;
import com.payment.service.chain.LoggingHandler;
import com.payment.service.chain.MethodValidationHandler;
import com.payment.service.chain.PaymentContext;
import com.payment.service.chain.PaymentExecutionHandler;
import com.payment.service.chain.PaymentHandler;
import com.payment.model.PaymentResult;

import java.util.Objects;

public class PaymentProcessor {
    private final PaymentHandler paymentChain;

    public PaymentProcessor() {
        this.paymentChain = buildDefaultChain();
    }

    public PaymentProcessor(PaymentHandler paymentChain) {
        this.paymentChain = Objects.requireNonNull(paymentChain, "Payment chain bos olamaz.");
    }

    public PaymentResult process(PaymentMethod method, double amount) {
        return paymentChain.handle(new PaymentContext(method, amount));
    }

    private PaymentHandler buildDefaultChain() {
        PaymentHandler logging = new LoggingHandler();
        logging
            .linkWith(new MethodValidationHandler())
            .linkWith(new AmountValidationHandler())
            .linkWith(new PaymentExecutionHandler());
        return logging;
    }
}
