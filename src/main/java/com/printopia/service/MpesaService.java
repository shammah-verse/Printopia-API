package com.printopia.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.printopia.config.MpesaConfig;
import com.printopia.dto.MpesaStkPushRequest;
import com.printopia.dto.MpesaStkPushResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class MpesaService {

    private final MpesaConfig mpesaConfig;
    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();

    public String getAccessToken() {
        String authString = mpesaConfig.getConsumerKey() + ":" + mpesaConfig.getConsumerSecret();
        String encodedAuth = Base64.getEncoder().encodeToString(authString.getBytes(StandardCharsets.UTF_8));

        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth(encodedAuth);
        
        HttpEntity<String> request = new HttpEntity<>(headers);
        
        String url = mpesaConfig.getBaseUrl() + "/oauth/v1/generate?grant_type=client_credentials";
        
        try {
            var response = restTemplate.exchange(url, org.springframework.http.HttpMethod.GET, request, Map.class);
            return (String) response.getBody().get("access_token");
        } catch (Exception e) {
            throw new RuntimeException("Failed to get Mpesa access token", e);
        }
    }

    public MpesaStkPushResponse performStkPush(MpesaStkPushRequest request) {
        String timestamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
        String passwordStr = mpesaConfig.getShortcode() + mpesaConfig.getPasskey() + timestamp;
        String password = Base64.getEncoder().encodeToString(passwordStr.getBytes(StandardCharsets.UTF_8));

        Map<String, Object> payload = new HashMap<>();
        payload.put("BusinessShortCode", mpesaConfig.getShortcode());
        payload.put("Password", password);
        payload.put("Timestamp", timestamp);
        payload.put("TransactionType", "CustomerPayBillOnline");
        payload.put("Amount", request.getAmount());
        payload.put("PartyA", request.getPhoneNumber()); // Should be in format 2547XXXXXXXX
        payload.put("PartyB", mpesaConfig.getShortcode());
        payload.put("PhoneNumber", request.getPhoneNumber());
        payload.put("CallBackURL", "https://yourdomain.com/api/checkout/mpesa-callback");
        payload.put("AccountReference", request.getAccountReference());
        payload.put("TransactionDesc", request.getTransactionDesc());

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(getAccessToken());
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(payload, headers);

        String url = mpesaConfig.getBaseUrl() + "/mpesa/stkpush/v1/processrequest";
        
        try {
            var response = restTemplate.postForEntity(url, entity, MpesaStkPushResponse.class);
            return response.getBody();
        } catch (Exception e) {
            throw new RuntimeException("Failed to initiate STK push", e);
        }
    }
}
