package com.printopia.service;

import com.printopia.dto.CommissionRequestDTO;
import com.printopia.model.CommissionRequest;
import com.printopia.model.enums.CommissionStatus;
import com.printopia.repository.CommissionRequestRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class CommissionServiceTest {

    @Mock
    private CommissionRequestRepository repository;

    @InjectMocks
    private CommissionService commissionService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCreateCommission() {
        CommissionRequestDTO dto = CommissionRequestDTO.builder().name("John").email("john@test.com").build();
        CommissionRequest saved = CommissionRequest.builder().id(1L).name("John").status(CommissionStatus.REVIEWING).build();
        
        when(repository.save(any(CommissionRequest.class))).thenReturn(saved);

        CommissionRequestDTO result = commissionService.createCommission(dto);
        
        assertEquals(1L, result.getId());
        assertEquals("John", result.getName());
        assertEquals(CommissionStatus.REVIEWING, result.getStatus());
        verify(repository, times(1)).save(any(CommissionRequest.class));
    }

    @Test
    void testGetAllCommissions() {
        CommissionRequest c1 = CommissionRequest.builder().id(1L).build();
        CommissionRequest c2 = CommissionRequest.builder().id(2L).build();
        when(repository.findAll()).thenReturn(List.of(c1, c2));

        List<CommissionRequestDTO> result = commissionService.getAllCommissions();
        assertEquals(2, result.size());
    }
}
