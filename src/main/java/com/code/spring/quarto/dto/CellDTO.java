package com.code.spring.quarto.dto;

import com.code.spring.quarto.entities.PieceEntity;

import lombok.Data;

@Data
public class CellDTO {
    private int row;
    private int column;
    private PieceEntity piece;
}
