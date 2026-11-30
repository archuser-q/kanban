package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity 
@Table (name="user_board")
@Getter @Setter 
public class UserBoards {
    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Integer id; 

    @Column (name = "user_id", nullable = false)
    private Integer userId;
    
    @Column (name = "board_id", nullable = false)
    private Integer boardId;

    @Column (nullable = false)
    private String role; 
}
