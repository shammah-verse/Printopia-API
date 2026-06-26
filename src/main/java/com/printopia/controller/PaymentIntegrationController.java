package com.printopia.controller;

import com.printopia.dto.WhatsappOrderRequest;
import com.printopia.model.Order;
import com.printopia.model.PaymentDetails;
import com.printopia.repository.OrderRepository;
import com.printopia.repository.PaymentDetailsRepository;
import com.printopia.service.StripePaymentService;
import com.printopia.service.MpesaPaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/checkout")
@RequiredArgsConstructor
public class PaymentIntegrationController {

    private final OrderRepository orderRepository;
    private final PaymentDetailsRepository paymentDetailsRepository;
    private final StripePaymentService stripePaymentService;
    private final MpesaPaymentService mpesaPaymentService;

    @PostMapping("/stripe/create-intent")
    public ResponseEntity<?> createStripeIntent(@RequestBody Map<String, Object> request) {
        // Calculate securely backend-side (Mocked here)
        BigDecimal total = new BigDecimal("150.00");
        String secret = stripePaymentService.generateClientSecret(total);
        return ResponseEntity.ok(Map.of("clientSecret", secret));
    }

    @PostMapping("/stripe/webhook")
    public ResponseEntity<?> handleStripeWebhook(@RequestBody String payload, @RequestHeader(value = "Stripe-Signature", required = false) String sigHeader) {
        if (stripePaymentService.verifyWebhookSignature(payload, sigHeader)) {
            return ResponseEntity.ok("Success");
        }
        return ResponseEntity.badRequest().build();
    }

    @PostMapping("/mpesa/stk-push")
    public ResponseEntity<?> initiateMpesaStkPush(@RequestBody Map<String, String> request) {
        String checkoutRequestId = mpesaPaymentService.initiateStkPush(request.get("phoneNumber"), request.get("amount"));
        return ResponseEntity.ok(Map.of("CheckoutRequestID", checkoutRequestId));
    }

    @PostMapping("/mpesa/callback")
    public ResponseEntity<?> handleMpesaCallback(@RequestBody Map<String, Object> payload) {
        return ResponseEntity.ok("Received");
    }

    @PostMapping("/whatsapp-order")
    public ResponseEntity<?> initiateWhatsappOrder(@RequestBody WhatsappOrderRequest request) {
        Optional<Order> orderOpt = orderRepository.findById(request.getOrderId());
        if (orderOpt.isEmpty()) {
            return ResponseEntity.badRequest().body("Order not found");
        }

        Order order = orderOpt.get();
        
        PaymentDetails details = paymentDetailsRepository.findByOrderId(order.getId());
        if (details == null) {
            details = PaymentDetails.builder()
                    .order(order)
                    .build();
        }
        
        details.setWhatsappReference("WA-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        details.setStatus("PENDING_WHATSAPP");
        paymentDetailsRepository.save(details);

        String whatsappUrl = "https://wa.me/" + request.getCustomerPhoneNumber() + "?text=" + 
                "Order Reference: " + details.getWhatsappReference() + ". " + request.getMessage();

        return ResponseEntity.ok(Map.of("whatsappRedirectUrl", whatsappUrl));
    }
}
