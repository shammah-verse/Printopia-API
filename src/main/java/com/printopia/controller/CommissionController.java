package com.printopia.controller;

import com.printopia.dto.CommissionRequestDTO;
import com.printopia.service.CommissionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/commissions")
@RequiredArgsConstructor
public class CommissionController {

    private final CommissionService commissionService;

    @PostMapping
    public ResponseEntity<CommissionRequestDTO> createCommission(@RequestBody CommissionRequestDTO dto) {
        return ResponseEntity.ok(commissionService.createCommission(dto));
    }

    @GetMapping
    public ResponseEntity<List<CommissionRequestDTO>> getAllCommissions() {
        return ResponseEntity.ok(commissionService.getAllCommissions());
    }
}
