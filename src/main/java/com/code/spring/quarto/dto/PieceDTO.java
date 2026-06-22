package com.code.spring.quarto.dto;
import com.code.spring.quarto.entities.*;

import lombok.Data;

@Data
public class PieceDTO {
    private Color color;
    private Size size;
    private Shape shape;
    private Boolean hole;
}
