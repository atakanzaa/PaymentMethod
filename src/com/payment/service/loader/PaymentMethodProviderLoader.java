package com.payment.service.loader;

import com.payment.providers.PaymentMethodProvider;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class PaymentMethodProviderLoader {
    private final Path configPath;

    public PaymentMethodProviderLoader(String configFilePath) {
        this.configPath = Path.of(configFilePath);
    }

    public List<PaymentMethodProvider> load() {
        List<String> classNames = readClassNames();
        List<PaymentMethodProvider> providers = new ArrayList<>();

        for (String className : classNames) {
            providers.add(instantiate(className));
        }

        return providers;
    }

    private List<String> readClassNames() {
        try {
            List<String> lines = Files.readAllLines(configPath);
            List<String> classNames = new ArrayList<>();

            for (String line : lines) {
                String trimmedLine = line.trim();
                if (!trimmedLine.isEmpty() && !trimmedLine.startsWith("#")) {
                    classNames.add(trimmedLine);
                }
            }
            return classNames;
        } catch (IOException e) {
            throw new IllegalStateException("Provider config dosyasi okunamadi: " + configPath, e);
        }
    }

    private PaymentMethodProvider instantiate(String className) {
        try {
            Class<?> clazz = Class.forName(className);
            Object instance = clazz.getDeclaredConstructor().newInstance();

            if (!(instance instanceof PaymentMethodProvider)) {
                throw new IllegalStateException(className + " PaymentMethodProvider degil.");
            }

            return (PaymentMethodProvider) instance;
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Provider olusturulamadi: " + className, e);
        }
    }
}
