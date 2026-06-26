package com.printopia.model;

import com.printopia.model.enums.CommissionStatus;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "commission_requests")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CommissionRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String email;

    private String phone;

    private String preferredMedium;

    private String estimatedSize;

    private String budgetRange;

    @Column(columnDefinition = "TEXT")
    private String designBrief;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CommissionStatus status;
}
