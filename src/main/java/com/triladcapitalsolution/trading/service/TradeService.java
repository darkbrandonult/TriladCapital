package com.triladcapitalsolution.trading.service;

import com.triladcapitalsolution.trading.domain.Trade;
import com.triladcapitalsolution.trading.dto.TradeDTO;
import com.triladcapitalsolution.trading.exception.ResourceNotFoundException;
import com.triladcapitalsolution.trading.repository.TradeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

// Business logic for Trade CRUD - called by TradeController; sets tradeDate and creationDate automatically
@Service
@Transactional
public class TradeService {

    private final TradeRepository tradeRepository;

    public TradeService(TradeRepository tradeRepository) {
        this.tradeRepository = tradeRepository;
    }

    public List<Trade> findAll() {
        return tradeRepository.findAll();
    }

    public Trade findById(Integer id) {
        // Throws ResourceNotFoundException if not found - caught by GlobalExceptionHandler
        return tradeRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Trade", id));
    }

    public Trade save(TradeDTO dto) {
        Trade trade = new Trade();
        mapDtoToEntity(dto, trade);
        // Both dates are set server-side; tradeDate marks when the trade was entered
        trade.setCreationDate(LocalDateTime.now());
        trade.setTradeDate(LocalDateTime.now());
        return tradeRepository.save(trade);
    }

    public Trade update(Integer id, TradeDTO dto) {
        Trade trade = findById(id);
        mapDtoToEntity(dto, trade);
        trade.setRevisionDate(LocalDateTime.now());
        return tradeRepository.save(trade);
    }

    public void delete(Integer id) {
        tradeRepository.deleteById(id);
    }

    // Reusable mapper shared by save() and update() to avoid duplicating field assignments
    private void mapDtoToEntity(TradeDTO dto, Trade entity) {
        entity.setAccount(dto.getAccount());
        entity.setType(dto.getType());
        entity.setBuyQuantity(dto.getBuyQuantity());
        entity.setSellQuantity(dto.getSellQuantity());
        entity.setBuyPrice(dto.getBuyPrice());
        entity.setSellPrice(dto.getSellPrice());
        entity.setSecurity(dto.getSecurity());
        entity.setStatus(dto.getStatus());
        entity.setTrader(dto.getTrader());
        entity.setBenchmark(dto.getBenchmark());
        entity.setBook(dto.getBook());
    }
}
