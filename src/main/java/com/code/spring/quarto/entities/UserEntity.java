package com.code.spring.quarto.entities;

import jakarta.persistence.Entity;
import lombok.Data;

@Data
@Entity
public class UserEntity extends BaseEntity{
    private String name;
    private int score;
    
}
