package com.triladcapitalsolution.trading.controller;

import com.triladcapitalsolution.trading.dto.RuleNameDTO;
import com.triladcapitalsolution.trading.service.RuleNameService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rulename")
public class RuleNameController {

    @Autowired
    private RuleNameService ruleNameService;

    @GetMapping
    public ResponseEntity<List<RuleNameDTO>> getAllRuleNames() {
        List<RuleNameDTO> ruleNames = ruleNameService.findAll();
        return ResponseEntity.ok(ruleNames);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RuleNameDTO> getRuleNameById(@PathVariable Integer id) {
        RuleNameDTO ruleName = ruleNameService.findById(id);
        return ResponseEntity.ok(ruleName);
    }

    @PostMapping
    public ResponseEntity<RuleNameDTO> createRuleName(@Valid @RequestBody RuleNameDTO ruleNameDTO) {
        RuleNameDTO savedRuleName = ruleNameService.save(ruleNameDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedRuleName);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RuleNameDTO> updateRuleName(@PathVariable Integer id, @Valid @RequestBody RuleNameDTO ruleNameDTO) {
        RuleNameDTO updatedRuleName = ruleNameService.update(id, ruleNameDTO);
        return ResponseEntity.ok(updatedRuleName);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRuleName(@PathVariable Integer id) {
        ruleNameService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
