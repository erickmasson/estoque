package com.projeto.estoque.services;

import com.projeto.estoque.entities.Product;
import com.projeto.estoque.repositories.ProductRepository;
import com.projeto.estoque.services.exceptions.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repository;

    @Transactional(readOnly = true)
    public List<Product> findAll(){
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Product findById(Long id){
        Optional<Product> obj = repository.findById(id);
        return obj.orElseThrow(() -> new ResourceNotFoundException(id));
    }

    @Transactional
    public Product insert(Product obj){
        return repository.save(obj);
    }

    @Transactional(readOnly = true)
    public List<Product> findProductsWithLowStock(){
        return repository.findProductsWithLowStock();
    }

    @Transactional
    public List<Product> findByDescription(String descricao){
        return repository.findByDescriptionContainingIgnoreCase(descricao);
    }
}
