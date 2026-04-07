package com.projeto.estoque.repositories;

import com.projeto.estoque.entities.Movement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovementRepository extends JpaRepository<Movement, Long> {
}
