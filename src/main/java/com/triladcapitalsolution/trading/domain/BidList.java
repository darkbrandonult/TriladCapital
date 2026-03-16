package com.triladcapitalsolution.trading.domain;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

// Mapped to the 'bidlist' table - managed by BidListRepository and BidListService
@Data
@Entity
@Table(name = "bidlist")
public class BidList {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(name = "account")
    private String account;
    
    @Column(name = "type")
    private String type;
    
    @Column(name = "bid_quantity")
    private Double bidQuantity;
    
    @Column(name = "ask_quantity")
    private Double askQuantity;
    
    @Column(name = "bid")
    private Double bid;
    
    @Column(name = "ask")
    private Double ask;
    
    @Column(name = "benchmark")
    private String benchmark;
    
    @Column(name = "bid_list_date")
    private LocalDateTime bidListDate;
    
    @Column(name = "commentary")
    private String commentary;
    
    @Column(name = "security")
    private String security;
    
    @Column(name = "status")
    private String status;
    
    @Column(name = "trader")
    private String trader;
    
    @Column(name = "book")
    private String book;
    
    @Column(name = "creation_name")
    private String creationName;
    
    @Column(name = "creation_date")
    private LocalDateTime creationDate;
    
    @Column(name = "revision_name")
    private String revisionName;
    
    @Column(name = "revision_date")
    private LocalDateTime revisionDate;
    
    @Column(name = "deal_name")
    private String dealName;
    
    @Column(name = "deal_type")
    private String dealType;
    
    @Column(name = "source_list_id")
    private String sourceListId;
    
    @Column(name = "side")
    private String side;
}
