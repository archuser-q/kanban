package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.*;

@Entity 
@Table (name="cards")
@Getter @Setter 
public class Cards {
    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Integer id; 

    @Column (name="column_id",nullable = false)
    private Integer columnId;
    
    @Column (name="assignee_id")
    private Integer assigneeId; 

    @Column (nullable = false)
    private String title; 

    @Column 
    private String description; 

    @Column (nullable = false)
    private BigDecimal position; 

    @Version 
    @Column (nullable = false)
    private Integer version=1; 
}
