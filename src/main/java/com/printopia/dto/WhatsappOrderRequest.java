package com.printopia.dto;

import lombok.Data;

@Data
public class WhatsappOrderRequest {
    private Long orderId;
    private String customerPhoneNumber;
    private String message;
}
