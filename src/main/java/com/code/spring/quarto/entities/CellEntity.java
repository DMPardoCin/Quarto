package com.code.spring.quarto.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import lombok.Data;

@Data
@Entity
public class CellEntity extends BaseEntity {
    private int row;
    private int column;

    @OneToOne
    private PieceEntity piece;

    @ManyToOne
    private GameEntity game;
}
