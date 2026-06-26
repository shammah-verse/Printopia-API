package com.printopia.service;

import org.springframework.stereotype.Service;
import java.util.UUID;

@Service
public class MpesaPaymentService {

    public String initiateStkPush(String phoneNumber, String amount) {
        // Mock STK Push logic without touching existing services
        return "CheckoutRequestID-" + UUID.randomUUID().toString();
    }
}
