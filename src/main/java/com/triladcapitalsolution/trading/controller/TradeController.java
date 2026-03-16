package com.triladcapitalsolution.trading.controller;

import com.triladcapitalsolution.trading.domain.Trade;
import com.triladcapitalsolution.trading.dto.TradeDTO;
import com.triladcapitalsolution.trading.service.TradeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// REST API for trade management - requires a valid JWT token (see SecurityConfig); delegates all logic to TradeService
@RestController
@RequestMapping("/api/trade")
public class TradeController {

    @Autowired
    private TradeService tradeService;

    @GetMapping
    public ResponseEntity<List<Trade>> getAllTrades() {
        List<Trade> trades = tradeService.findAll();
        return ResponseEntity.ok(trades);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Trade> getTradeById(@PathVariable Integer id) {
        Trade trade = tradeService.findById(id);
        return ResponseEntity.ok(trade);
    }

    @PostMapping
    public ResponseEntity<Trade> createTrade(@Valid @RequestBody TradeDTO tradeDTO) {
        Trade savedTrade = tradeService.save(tradeDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedTrade);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Trade> updateTrade(@PathVariable Integer id, @Valid @RequestBody TradeDTO tradeDTO) {
        Trade updatedTrade = tradeService.update(id, tradeDTO);
        return ResponseEntity.ok(updatedTrade);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTrade(@PathVariable Integer id) {
        tradeService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
