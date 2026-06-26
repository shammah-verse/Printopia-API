package com.printopia.service;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.UUID;

@Service
public class StripePaymentService {

    public String generateClientSecret(BigDecimal amount) {
        // Mock Stripe intent creation without modifying existing code
        return "pi_" + UUID.randomUUID().toString() + "_secret_mock";
    }

    public boolean verifyWebhookSignature(String payload, String signature) {
        // Mock webhook validation
        return true;
    }
}
