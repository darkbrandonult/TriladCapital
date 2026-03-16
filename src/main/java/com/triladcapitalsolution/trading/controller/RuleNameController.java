package com.triladcapitalsolution.trading.controller;

import com.triladcapitalsolution.trading.domain.RuleName;
import com.triladcapitalsolution.trading.dto.RuleNameDTO;
import com.triladcapitalsolution.trading.service.RuleNameService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// REST API for rule name management - requires a valid JWT token (see SecurityConfig); delegates all logic to RuleNameService
@RestController
@RequestMapping("/api/rulename")
public class RuleNameController {

    @Autowired
    private RuleNameService ruleNameService;

    @GetMapping
    public ResponseEntity<List<RuleName>> getAllRuleNames() {
        List<RuleName> ruleNames = ruleNameService.findAll();
        return ResponseEntity.ok(ruleNames);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RuleName> getRuleNameById(@PathVariable Integer id) {
        RuleName ruleName = ruleNameService.findById(id);
        return ResponseEntity.ok(ruleName);
    }

    @PostMapping
    public ResponseEntity<RuleName> createRuleName(@Valid @RequestBody RuleNameDTO ruleNameDTO) {
        RuleName savedRuleName = ruleNameService.save(ruleNameDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedRuleName);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RuleName> updateRuleName(@PathVariable Integer id, @Valid @RequestBody RuleNameDTO ruleNameDTO) {
        RuleName updatedRuleName = ruleNameService.update(id, ruleNameDTO);
        return ResponseEntity.ok(updatedRuleName);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRuleName(@PathVariable Integer id) {
        ruleNameService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
