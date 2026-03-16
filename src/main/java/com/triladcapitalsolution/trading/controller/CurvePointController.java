package com.triladcapitalsolution.trading.controller;

import com.triladcapitalsolution.trading.domain.CurvePoint;
import com.triladcapitalsolution.trading.dto.CurvePointDTO;
import com.triladcapitalsolution.trading.service.CurvePointService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// REST API for curve point management - requires a valid JWT token (see SecurityConfig); delegates all logic to CurvePointService
@RestController
@RequestMapping("/api/curvepoint")
public class CurvePointController {

    @Autowired
    private CurvePointService curvePointService;

    @GetMapping
    public ResponseEntity<List<CurvePoint>> getAllCurvePoints() {
        List<CurvePoint> curvePoints = curvePointService.findAll();
        return ResponseEntity.ok(curvePoints);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CurvePoint> getCurvePointById(@PathVariable Integer id) {
        CurvePoint curvePoint = curvePointService.findById(id);
        return ResponseEntity.ok(curvePoint);
    }

    @PostMapping
    public ResponseEntity<CurvePoint> createCurvePoint(@Valid @RequestBody CurvePointDTO curvePointDTO) {
        CurvePoint savedCurvePoint = curvePointService.save(curvePointDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedCurvePoint);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CurvePoint> updateCurvePoint(@PathVariable Integer id, @Valid @RequestBody CurvePointDTO curvePointDTO) {
        CurvePoint updatedCurvePoint = curvePointService.update(id, curvePointDTO);
        return ResponseEntity.ok(updatedCurvePoint);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCurvePoint(@PathVariable Integer id) {
        curvePointService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
