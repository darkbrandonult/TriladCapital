package com.triladcapitalsolution.trading.service;

import com.triladcapitalsolution.trading.domain.CurvePoint;
import com.triladcapitalsolution.trading.dto.CurvePointDTO;
import com.triladcapitalsolution.trading.exception.ResourceNotFoundException;
import com.triladcapitalsolution.trading.repository.CurvePointRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

// Business logic for CurvePoint CRUD - called by CurvePointController; sets asOfDate and creationDate automatically
@Service
@Transactional
public class CurvePointService {

    private final CurvePointRepository curvePointRepository;

    public CurvePointService(CurvePointRepository curvePointRepository) {
        this.curvePointRepository = curvePointRepository;
    }

    public List<CurvePoint> findAll() {
        return curvePointRepository.findAll();
    }

    public CurvePoint findById(Integer id) {
        // Throws ResourceNotFoundException if not found - caught by GlobalExceptionHandler
        return curvePointRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("CurvePoint", id));
    }

    public CurvePoint save(CurvePointDTO dto) {
        CurvePoint curvePoint = new CurvePoint();
        curvePoint.setCurveId(dto.getCurveId());
        curvePoint.setTerm(dto.getTerm());
        curvePoint.setValue(dto.getValue());
        curvePoint.setCreationDate(LocalDateTime.now());
        curvePoint.setAsOfDate(LocalDateTime.now());
        return curvePointRepository.save(curvePoint);
    }

    public CurvePoint update(Integer id, CurvePointDTO dto) {
        CurvePoint curvePoint = findById(id);
        curvePoint.setCurveId(dto.getCurveId());
        curvePoint.setTerm(dto.getTerm());
        curvePoint.setValue(dto.getValue());
        return curvePointRepository.save(curvePoint);
    }

    public void delete(Integer id) {
        curvePointRepository.deleteById(id);
    }
}
