package com.projeto.estoque.controllers;

import com.projeto.estoque.dto.ProductDTO;
import com.projeto.estoque.entities.Product;
import com.projeto.estoque.services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(value = "/products")
public class ProductController {

    @Autowired
    private ProductService service;

    @GetMapping
    public ResponseEntity<List<ProductDTO>> findAll(){
        List<Product> list = service.findAll();
        List<ProductDTO> listDto = list.stream().map(ProductDTO::new).collect(Collectors.toList());
        return ResponseEntity.ok().body(listDto);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<ProductDTO> findById(@PathVariable Long id){
        Product obj = service.findById(id);
        return ResponseEntity.ok().body(new ProductDTO(obj));
    }

    @GetMapping(value = "/low-stock")
    public ResponseEntity<List<ProductDTO>> findLowStock(){
        List<Product> list = service.findProductsWithLowStock();
        List<ProductDTO> listDto = list.stream().map(ProductDTO::new).collect(Collectors.toList());
        return ResponseEntity.ok().body(listDto);
    }

    @GetMapping(value = "/search")
    public ResponseEntity<List<ProductDTO>> findByDescription(@RequestParam String descricao){
        List<Product> list = service.findByDescription(descricao);
        List<ProductDTO> listDto = list.stream().map(ProductDTO::new).collect(Collectors.toList());
        return ResponseEntity.ok().body(listDto);
    }
}
