package com.projeto.estoque.repositories;

import com.projeto.estoque.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    @Query("SELECT p FROM Product p WHERE " +
            "((SELECT COALESCE(SUM(m.quantidade), 0) FROM Movement m WHERE m.produto = p AND m.tipo_movimento = 0) - " +
            "(SELECT COALESCE(SUM(m.quantidade), 0) FROM Movement m WHERE m.produto = p AND m.tipo_movimento = 1)) " +
            "< p.quantidade_minima")
    List<Product> findProductsWithLowStock();

    List<Product> findByDescriptionContainingIgnoreCase(String descricao);
}
