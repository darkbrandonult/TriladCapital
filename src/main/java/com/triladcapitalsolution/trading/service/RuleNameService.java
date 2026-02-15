package com.triladcapitalsolution.trading.service;

import com.triladcapitalsolution.trading.domain.RuleName;
import com.triladcapitalsolution.trading.dto.RuleNameDTO;
import com.triladcapitalsolution.trading.repository.RuleNameRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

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
        return ruleNameRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("RuleName not found with id: " + id));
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
