package com.triladcapitalsolution.trading.controller;

import com.triladcapitalsolution.trading.dto.BidListDTO;
import com.triladcapitalsolution.trading.service.BidListService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bidlist")
public class BidListController {

    @Autowired
    private BidListService bidListService;

    @GetMapping
    public ResponseEntity<List<BidListDTO>> getAllBidLists() {
        List<BidListDTO> bidLists = bidListService.findAll();
        return ResponseEntity.ok(bidLists);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BidListDTO> getBidListById(@PathVariable Integer id) {
        BidListDTO bidList = bidListService.findById(id);
        return ResponseEntity.ok(bidList);
    }

    @PostMapping
    public ResponseEntity<BidListDTO> createBidList(@Valid @RequestBody BidListDTO bidListDTO) {
        BidListDTO savedBidList = bidListService.save(bidListDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedBidList);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BidListDTO> updateBidList(@PathVariable Integer id, @Valid @RequestBody BidListDTO bidListDTO) {
        BidListDTO updatedBidList = bidListService.update(id, bidListDTO);
        return ResponseEntity.ok(updatedBidList);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBidList(@PathVariable Integer id) {
        bidListService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
