package com.projeto.estoque.controllers;

import com.projeto.estoque.dto.MovementDTO;
import com.projeto.estoque.entities.Movement;
import com.projeto.estoque.services.MovementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping(value = "/movements")
public class MovementController {

    @Autowired
    private MovementService service;

    @PostMapping
    public ResponseEntity<MovementDTO> insert(@RequestBody Movement obj) {
        obj = service.insert(obj);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(obj.getId()).toUri();

        return ResponseEntity.created(uri).body(new MovementDTO(obj));
    }
}
