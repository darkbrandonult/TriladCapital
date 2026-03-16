package com.triladcapitalsolution.trading.service;

import com.triladcapitalsolution.trading.domain.RuleName;
import com.triladcapitalsolution.trading.dto.RuleNameDTO;
import com.triladcapitalsolution.trading.exception.ResourceNotFoundException;
import com.triladcapitalsolution.trading.repository.RuleNameRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

// Business logic for RuleName CRUD - called by RuleNameController; maps RuleNameDTO fields to the RuleName entity
@Service
@Transactional
public class RuleNameService {

    private final RuleNameRepository ruleNameRepository;

    public RuleNameService(RuleNameRepository ruleNameRepository) {
        this.ruleNameRepository = ruleNameRepository;
    }

    public List<RuleName> findAll() {
        return ruleNameRepository.findAll();
    }

    public RuleName findById(Integer id) {
        // Throws ResourceNotFoundException if not found - caught by GlobalExceptionHandler
        return ruleNameRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("RuleName", id));
    }

    public RuleName save(RuleNameDTO dto) {
        RuleName ruleName = new RuleName();
        ruleName.setName(dto.getName());
        ruleName.setDescription(dto.getDescription());
        ruleName.setJson(dto.getJson());
        ruleName.setTemplate(dto.getTemplate());
        ruleName.setSqlStr(dto.getSqlStr());
        ruleName.setSqlPart(dto.getSqlPart());
        return ruleNameRepository.save(ruleName);
    }

    public RuleName update(Integer id, RuleNameDTO dto) {
        RuleName ruleName = findById(id);
        ruleName.setName(dto.getName());
        ruleName.setDescription(dto.getDescription());
        ruleName.setJson(dto.getJson());
        ruleName.setTemplate(dto.getTemplate());
        ruleName.setSqlStr(dto.getSqlStr());
        ruleName.setSqlPart(dto.getSqlPart());
        return ruleNameRepository.save(ruleName);
    }

    public void delete(Integer id) {
        ruleNameRepository.deleteById(id);
    }
}
