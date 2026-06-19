package com.code.spring.quarto.entities;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne    ;
import lombok.Data;

@Data
@Entity
public class GameEntity extends BaseEntity{

    private int seatsTaken;
    @OneToOne
    private UserEntity currentPlayer;

    @OneToOne
    private PieceEntity selectedPiece;

    private boolean status;

    @OneToMany(mappedBy="game")
    private List<CellEntity> board=new ArrayList<>();
}
