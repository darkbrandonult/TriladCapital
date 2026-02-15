package com.triladcapitalsolution.trading.controller;

import com.triladcapitalsolution.trading.dto.TradeDTO;
import com.triladcapitalsolution.trading.service.TradeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/trade")
public class TradeController {

    @Autowired
    private TradeService tradeService;

    @GetMapping
    public ResponseEntity<List<TradeDTO>> getAllTrades() {
        List<TradeDTO> trades = tradeService.findAll();
        return ResponseEntity.ok(trades);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TradeDTO> getTradeById(@PathVariable Integer id) {
        TradeDTO trade = tradeService.findById(id);
        return ResponseEntity.ok(trade);
    }

    @PostMapping
    public ResponseEntity<TradeDTO> createTrade(@Valid @RequestBody TradeDTO tradeDTO) {
        TradeDTO savedTrade = tradeService.save(tradeDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedTrade);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TradeDTO> updateTrade(@PathVariable Integer id, @Valid @RequestBody TradeDTO tradeDTO) {
        TradeDTO updatedTrade = tradeService.update(id, tradeDTO);
        return ResponseEntity.ok(updatedTrade);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTrade(@PathVariable Integer id) {
        tradeService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
