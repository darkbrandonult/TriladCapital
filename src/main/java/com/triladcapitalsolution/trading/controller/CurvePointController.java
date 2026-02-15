package com.triladcapitalsolution.trading.controller;

import com.triladcapitalsolution.trading.dto.CurvePointDTO;
import com.triladcapitalsolution.trading.service.CurvePointService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/curvepoint")
public class CurvePointController {

    @Autowired
    private CurvePointService curvePointService;

    @GetMapping
    public ResponseEntity<List<CurvePointDTO>> getAllCurvePoints() {
        List<CurvePointDTO> curvePoints = curvePointService.findAll();
        return ResponseEntity.ok(curvePoints);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CurvePointDTO> getCurvePointById(@PathVariable Integer id) {
        CurvePointDTO curvePoint = curvePointService.findById(id);
        return ResponseEntity.ok(curvePoint);
    }

    @PostMapping
    public ResponseEntity<CurvePointDTO> createCurvePoint(@Valid @RequestBody CurvePointDTO curvePointDTO) {
        CurvePointDTO savedCurvePoint = curvePointService.save(curvePointDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedCurvePoint);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CurvePointDTO> updateCurvePoint(@PathVariable Integer id, @Valid @RequestBody CurvePointDTO curvePointDTO) {
        CurvePointDTO updatedCurvePoint = curvePointService.update(id, curvePointDTO);
        return ResponseEntity.ok(updatedCurvePoint);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCurvePoint(@PathVariable Integer id) {
        curvePointService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
