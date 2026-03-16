package com.triladcapitalsolution.trading.controller;

import com.triladcapitalsolution.trading.domain.BidList;
import com.triladcapitalsolution.trading.dto.BidListDTO;
import com.triladcapitalsolution.trading.service.BidListService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// REST API for bid list management - requires a valid JWT token (see SecurityConfig); delegates all logic to BidListService
@RestController
@RequestMapping("/api/bidlist")
public class BidListController {

    @Autowired
    private BidListService bidListService;

    @GetMapping
    public ResponseEntity<List<BidList>> getAllBidLists() {
        List<BidList> bidLists = bidListService.findAll();
        return ResponseEntity.ok(bidLists);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BidList> getBidListById(@PathVariable Integer id) {
        BidList bidList = bidListService.findById(id);
        return ResponseEntity.ok(bidList);
    }

    @PostMapping
    public ResponseEntity<BidList> createBidList(@Valid @RequestBody BidListDTO bidListDTO) {
        BidList savedBidList = bidListService.save(bidListDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedBidList);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BidList> updateBidList(@PathVariable Integer id, @Valid @RequestBody BidListDTO bidListDTO) {
        BidList updatedBidList = bidListService.update(id, bidListDTO);
        return ResponseEntity.ok(updatedBidList);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBidList(@PathVariable Integer id) {
        bidListService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
