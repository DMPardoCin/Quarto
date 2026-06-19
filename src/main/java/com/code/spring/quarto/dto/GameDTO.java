package com.code.spring.quarto.dto;

import com.code.spring.quarto.entities.PieceEntity;
import com.code.spring.quarto.entities.UserEntity;
import lombok.Data;

@Data
public class GameDTO {
    private int seatsTaken;
    private boolean status;
    private UserEntity selectedPlayer;
    private PieceEntity selectedPiece;
}
