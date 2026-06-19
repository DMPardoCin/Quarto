package com.code.spring.quarto.dto;

import com.code.spring.quarto.entities.CellEntity;
import java.util.ArrayList;
import java.util.List;
import lombok.Data;

@Data
public class GameDetailDTO extends GameDTO {
    private List<CellEntity> board = new ArrayList<>();
}
