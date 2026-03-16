package com.triladcapitalsolution.trading.service;

import com.triladcapitalsolution.trading.domain.BidList;
import com.triladcapitalsolution.trading.dto.BidListDTO;
import com.triladcapitalsolution.trading.exception.ResourceNotFoundException;
import com.triladcapitalsolution.trading.repository.BidListRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

// Unit tests for BidListService - verifies CRUD logic, timestamp setting, and DTO-to-entity mapping
@ExtendWith(MockitoExtension.class)
class BidListServiceTest {

    @Mock
    private BidListRepository bidListRepository;

    @InjectMocks
    private BidListService bidListService;

    private BidList sampleBidList;

    @BeforeEach
    void setUp() {
        sampleBidList = new BidList();
        sampleBidList.setId(1);
        sampleBidList.setAccount("ACC-FR-001");
        sampleBidList.setType("Government Bond");
        sampleBidList.setBidQuantity(150000.0);
        sampleBidList.setCreationDate(LocalDateTime.now());
    }

    @Test
    void findAll_returnsAllBidLists() {
        when(bidListRepository.findAll()).thenReturn(List.of(sampleBidList));

        List<BidList> result = bidListService.findAll();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getAccount()).isEqualTo("ACC-FR-001");
    }

    @Test
    void findById_existingId_returnsBidList() {
        when(bidListRepository.findById(1)).thenReturn(Optional.of(sampleBidList));

        BidList result = bidListService.findById(1);

        assertThat(result.getType()).isEqualTo("Government Bond");
    }

    @Test
    void findById_missingId_throwsResourceNotFoundException() {
        when(bidListRepository.findById(99)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> bidListService.findById(99))
            .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void save_setsCreationDateAndPersists() {
        BidListDTO dto = new BidListDTO();
        dto.setAccount("ACC-TEST");
        dto.setType("Corporate Bond");
        dto.setBidQuantity(50000.0);

        when(bidListRepository.save(any(BidList.class))).thenAnswer(inv -> inv.getArgument(0));

        BidList saved = bidListService.save(dto);

        // creationDate must be set server-side, never null
        assertThat(saved.getCreationDate()).isNotNull();
        assertThat(saved.getAccount()).isEqualTo("ACC-TEST");
    }

    @Test
    void update_existingBidList_setsRevisionDate() {
        BidListDTO dto = new BidListDTO();
        dto.setAccount("ACC-UPDATED");
        dto.setType("Treasury");
        dto.setBidQuantity(20000.0);

        when(bidListRepository.findById(1)).thenReturn(Optional.of(sampleBidList));
        when(bidListRepository.save(any(BidList.class))).thenAnswer(inv -> inv.getArgument(0));

        BidList updated = bidListService.update(1, dto);

        // revisionDate is set on every update to track modification history
        assertThat(updated.getRevisionDate()).isNotNull();
        assertThat(updated.getAccount()).isEqualTo("ACC-UPDATED");
    }

    @Test
    void delete_callsRepository() {
        doNothing().when(bidListRepository).deleteById(1);

        bidListService.delete(1);

        verify(bidListRepository).deleteById(1);
    }
}
