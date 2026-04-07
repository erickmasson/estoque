package com.projeto.estoque.controllers;

import com.projeto.estoque.entities.Product;
import com.projeto.estoque.services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/products")
public class ProductController {

    @Autowired
    private ProductService service;

    @GetMapping
    public ResponseEntity<List<Product>> findAll(){
        List<Product> list = service.findAll();
        return ResponseEntity.ok().body(list);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<Product> findById(@PathVariable Long id){
        Product obj = service.findById(id);
        return ResponseEntity.ok().body(obj);
    }

    @GetMapping(value = "/low-stock")
    public ResponseEntity<List<Product>> findLowStock(){
        List<Product> list = service.findProductsWithLowStock();
        return ResponseEntity.ok().body(list);
    }

    @GetMapping(value = "/search")
    public ResponseEntity<List<Product>> findByDescription(@RequestParam String descricao){
        List<Product> list = service.findByDescription(descricao);
        return ResponseEntity.ok().body(list);
    }
}
