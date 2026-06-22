package com.code.spring.quarto.services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.code.spring.quarto.entities.PieceEntity;
import com.code.spring.quarto.exceptions.EntityNotFoundException;
import com.code.spring.quarto.exceptions.IllegalOperationException;
import com.code.spring.quarto.repositories.PieceRepository;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class PieceService {

    @Autowired
    private PieceRepository pieceRepository;

    @Transactional
    public PieceEntity createPiece(PieceEntity piece)throws EntityNotFoundException, IllegalOperationException{
        log.info("inicia creacion de pieza");

        if(piece.getColor()!=null && piece.getShape()!=null && piece.getSize()!=null){
            return pieceRepository.save(piece);
        }else{
            throw new IllegalOperationException("todos los campos tienen que estar llenos");
        }
    }

    @Transactional
    public PieceEntity updatePiece(Long id, PieceEntity pieceEntity)throws EntityNotFoundException{
        log.info("inicia proceso de actualizacion de la pieza");

        Optional<PieceEntity>pieceOptional=pieceRepository.findById(id);
        if(pieceOptional.isEmpty()){
            throw new EntityNotFoundException("Pieza no encontrada");
        }
        PieceEntity existingPiece=pieceOptional.get();

        if(pieceEntity.getColor()!=null){
            existingPiece.setColor(pieceEntity.getColor());
        }
        if(pieceEntity.getShape()!=null){
            existingPiece.setShape(pieceEntity.getShape());
        }
        if(pieceEntity.getSize()!=null){
            existingPiece.setSize(pieceEntity.getSize());
        }
        if(pieceEntity.getHole()!=null){
            existingPiece.setHole(pieceEntity.getHole());
        }

        return pieceRepository.save(existingPiece);
    }

    @Transactional
    public void deletePiece(Long id) throws EntityNotFoundException{
        log.info("iniciando proceso de borrar una pieza");
        Optional<PieceEntity>pieceOptional=pieceRepository.findById(id);
        if(pieceOptional.isEmpty()){
            throw new EntityNotFoundException("Pieza no encontrada");
        }
        pieceRepository.deleteById(id);

    }
}
