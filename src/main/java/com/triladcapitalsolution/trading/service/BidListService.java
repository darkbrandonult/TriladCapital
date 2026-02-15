package com.triladcapitalsolution.trading.service;

import com.triladcapitalsolution.trading.domain.BidList;
import com.triladcapitalsolution.trading.dto.BidListDTO;
import com.triladcapitalsolution.trading.repository.BidListRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class BidListService {

    private final BidListRepository bidListRepository;

    public BidListService(BidListRepository bidListRepository) {
        this.bidListRepository = bidListRepository;
    }

    public List<BidList> findAll() {
        return bidListRepository.findAll();
    }

    public BidList findById(Integer id) {
        return bidListRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("BidList not found with id: " + id));
    }

    public BidList save(BidListDTO dto) {
        BidList bidList = new BidList();
        mapDtoToEntity(dto, bidList);
        bidList.setCreationDate(LocalDateTime.now());
        return bidListRepository.save(bidList);
    }

    public BidList update(Integer id, BidListDTO dto) {
        BidList bidList = findById(id);
        mapDtoToEntity(dto, bidList);
        bidList.setRevisionDate(LocalDateTime.now());
        return bidListRepository.save(bidList);
    }

    public void delete(Integer id) {
        bidListRepository.deleteById(id);
    }

    private void mapDtoToEntity(BidListDTO dto, BidList entity) {
        entity.setAccount(dto.getAccount());
        entity.setType(dto.getType());
        entity.setBidQuantity(dto.getBidQuantity());
        entity.setAskQuantity(dto.getAskQuantity());
        entity.setBid(dto.getBid());
        entity.setAsk(dto.getAsk());
        entity.setBenchmark(dto.getBenchmark());
        entity.setCommentary(dto.getCommentary());
        entity.setSecurity(dto.getSecurity());
        entity.setStatus(dto.getStatus());
        entity.setTrader(dto.getTrader());
        entity.setBook(dto.getBook());
    }
}
