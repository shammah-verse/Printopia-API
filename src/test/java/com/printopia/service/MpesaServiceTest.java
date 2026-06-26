package com.printopia.service;

import com.printopia.config.MpesaConfig;
import com.printopia.dto.MpesaStkPushRequest;
import com.printopia.dto.MpesaStkPushResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

class MpesaServiceTest {

    @Mock
    private MpesaConfig mpesaConfig;

    @Mock
    private RestTemplate restTemplate;

    @InjectMocks
    private MpesaService mpesaService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        when(mpesaConfig.getConsumerKey()).thenReturn("key");
        when(mpesaConfig.getConsumerSecret()).thenReturn("secret");
        when(mpesaConfig.getBaseUrl()).thenReturn("http://localhost");
        when(mpesaConfig.getShortcode()).thenReturn("12345");
        when(mpesaConfig.getPasskey()).thenReturn("passkey");
    }

    @Test
    void testGetAccessToken() {
        Map<String, String> tokenResponse = Map.of("access_token", "mockToken123");
        when(restTemplate.exchange(anyString(), eq(HttpMethod.GET), any(HttpEntity.class), eq(Map.class)))
                .thenReturn(ResponseEntity.ok(tokenResponse));

        String token = mpesaService.getAccessToken();
        assertEquals("mockToken123", token);
    }

    @Test
    void testPerformStkPush() {
        // Mock token
        Map<String, String> tokenResponse = Map.of("access_token", "mockToken123");
        when(restTemplate.exchange(contains("/oauth/v1/generate"), eq(HttpMethod.GET), any(HttpEntity.class), eq(Map.class)))
                .thenReturn(ResponseEntity.ok(tokenResponse));

        // Mock STK push
        MpesaStkPushResponse mockResponse = new MpesaStkPushResponse();
        mockResponse.setResponseCode("0");
        when(restTemplate.postForEntity(contains("/mpesa/stkpush/v1/processrequest"), any(HttpEntity.class), eq(MpesaStkPushResponse.class)))
                .thenReturn(ResponseEntity.ok(mockResponse));

        MpesaStkPushRequest request = new MpesaStkPushRequest("254712345678", "100", "Ref", "Desc");
        MpesaStkPushResponse response = mpesaService.performStkPush(request);
        
        assertNotNull(response);
        assertEquals("0", response.getResponseCode());
    }
}
