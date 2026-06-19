package com.code.spring.quarto.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.code.spring.quarto.entities.GameEntity;

@Repository
public interface GameRepository extends JpaRepository<GameEntity, Long>{

}
