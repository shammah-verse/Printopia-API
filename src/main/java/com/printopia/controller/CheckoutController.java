package com.printopia.controller;

import com.printopia.dto.MpesaStkPushRequest;
import com.printopia.dto.MpesaStkPushResponse;
import com.printopia.service.MpesaService;
import com.printopia.service.StripeService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/checkout")
@RequiredArgsConstructor
public class CheckoutController {

    private final StripeService stripeService;
    private final MpesaService mpesaService;

    @PostMapping("/mpesa-stk-push")
    public ResponseEntity<?> initiateMpesaStkPush(@RequestBody MpesaStkPushRequest request) {
        try {
            MpesaStkPushResponse response = mpesaService.performStkPush(request);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/mpesa-callback")
    public ResponseEntity<String> handleMpesaCallback(@RequestBody Map<String, Object> payload) {
        // Here you would process the callback payload from Safaricom
        // to update the order status
        return ResponseEntity.ok("Received");
    }

    @PostMapping("/create-payment-intent")
    public ResponseEntity<?> createPaymentIntent(@RequestBody CheckoutRequest request) {
        try {
            // In a real application, you should fetch prices from the DB based on the item IDs
            // and calculate the totalAmount securely here.
            // For now, we simulate a calculated total.
            BigDecimal calculatedTotal = new BigDecimal("100.00"); // Example

            String clientSecret = stripeService.createPaymentIntent(calculatedTotal, "usd");
            return ResponseEntity.ok(Map.of("clientSecret", clientSecret));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/webhook")
    public ResponseEntity<String> handleStripeWebhook(@RequestBody String payload, @RequestHeader("Stripe-Signature") String sigHeader) {
        // Here you would verify the signature using the stripe-java library
        // and process the event (e.g., payment_intent.succeeded) to update the Order status.
        return ResponseEntity.ok("Received");
    }
}

@Data
class CheckoutRequest {
    private List<CartItem> items;

    @Data
    static class CartItem {
        private Long productId;
        private Integer quantity;
    }
}
