package com.printopia.controller;

import com.printopia.service.CloudinaryIntegrationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/media")
@RequiredArgsConstructor
public class CloudinaryIntegrationController {

    private final CloudinaryIntegrationService cloudinaryIntegrationService;

    @GetMapping("/optimize")
    public ResponseEntity<?> getOptimizedImageUrl(@RequestParam String publicId) {
        String optimizedUrl = cloudinaryIntegrationService.generateOptimizedUrl(publicId);
        return ResponseEntity.ok(Map.of("optimizedUrl", optimizedUrl));
    }
}
