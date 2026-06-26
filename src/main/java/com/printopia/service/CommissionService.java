package com.printopia.service;

import com.printopia.dto.CommissionRequestDTO;
import com.printopia.model.CommissionRequest;
import com.printopia.model.enums.CommissionStatus;
import com.printopia.repository.CommissionRequestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CommissionService {

    private final CommissionRequestRepository repository;

    public CommissionRequestDTO createCommission(CommissionRequestDTO dto) {
        CommissionRequest request = CommissionRequest.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .preferredMedium(dto.getPreferredMedium())
                .estimatedSize(dto.getEstimatedSize())
                .budgetRange(dto.getBudgetRange())
                .designBrief(dto.getDesignBrief())
                .status(CommissionStatus.REVIEWING) // Default status for new requests
                .build();

        CommissionRequest saved = repository.save(request);
        return mapToDTO(saved);
    }

    public List<CommissionRequestDTO> getAllCommissions() {
        return repository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    private CommissionRequestDTO mapToDTO(CommissionRequest request) {
        return CommissionRequestDTO.builder()
                .id(request.getId())
                .name(request.getName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .preferredMedium(request.getPreferredMedium())
                .estimatedSize(request.getEstimatedSize())
                .budgetRange(request.getBudgetRange())
                .designBrief(request.getDesignBrief())
                .status(request.getStatus())
                .build();
    }
}
