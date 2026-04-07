package com.projeto.estoque.services;

import com.projeto.estoque.entities.Movement;
import com.projeto.estoque.repositories.MovementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MovementService {

    @Autowired
    private MovementRepository repository;

    @Transactional(readOnly = true)
    public List<Movement> findAll(){
        return repository.findAll();
    }

    @Transactional
    public Movement insert(Movement obj){
        return repository.save(obj);
    }
}
