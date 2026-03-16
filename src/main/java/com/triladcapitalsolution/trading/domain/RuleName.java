package com.triladcapitalsolution.trading.domain;

import jakarta.persistence.*;
import lombok.Data;

// Mapped to the 'rule_name' table - stores trading rules and their SQL/JSON representations; managed by RuleNameService
@Data
@Entity
@Table(name = "rule_name")
public class RuleName {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(name = "name")
    private String name;
    
    @Column(name = "description")
    private String description;
    
    @Column(name = "json")
    private String json;
    
    @Column(name = "template")
    private String template;
    
    @Column(name = "sql_str")
    private String sqlStr;
    
    @Column(name = "sql_part")
    private String sqlPart;
}
