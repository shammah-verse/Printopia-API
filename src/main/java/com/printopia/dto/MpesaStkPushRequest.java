package com.printopia.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MpesaStkPushRequest {
    private String phoneNumber;
    private String amount;
    private String accountReference;
    private String transactionDesc;
}
