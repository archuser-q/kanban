package com.example.demo.entity;

import  jakarta.persistence.*;
import lombok.*;

@Entity 
@Table (name="boards")
@Getter @Setter 
public class Boards {
    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private int id; 

    @Column (nullable = false)
    private String title; 
}
