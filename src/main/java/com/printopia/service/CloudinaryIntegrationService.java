package com.printopia.service;

import org.springframework.stereotype.Service;

@Service
public class CloudinaryIntegrationService {

    public String generateOptimizedUrl(String publicId) {
        // Mocking Cloudinary integration without modifying existing CloudinaryService
        return String.format("https://res.cloudinary.com/demo/image/upload/f_auto,q_auto/%s", publicId);
    }
}
