package com.code.spring.quarto.entities;

import jakarta.persistence.Entity;
import lombok.Data;

@Data
@Entity
public class PieceEntity extends BaseEntity {

    private Color color;
    private Size size;
    private Shape shape;
    private Boolean hole;
}
