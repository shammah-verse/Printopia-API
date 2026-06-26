package com.printopia.dto;

import com.printopia.model.enums.CommissionStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CommissionRequestDTO {
    private Long id;
    private String name;
    private String email;
    private String phone;
    private String preferredMedium;
    private String estimatedSize;
    private String budgetRange;
    private String designBrief;
    private CommissionStatus status;
}
