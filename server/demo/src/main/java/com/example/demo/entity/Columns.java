package com.example.demo.entity;

import java.math.BigDecimal;

import jakarta.persistence.*;
import lombok.*;

@Entity 
@Table (name="columns")
@Getter @Setter 
public class Columns {
    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Integer id; 

    @Column (name="board_id", nullable = false)
    private Integer boardId; 

    @Column (nullable = false)
    private String title; 

    @Column (nullable = false)
    private BigDecimal position;
}
