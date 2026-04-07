package com.projeto.estoque.config;

import com.projeto.estoque.entities.Movement;
import com.projeto.estoque.entities.Product;
import com.projeto.estoque.entities.enums.MovementType;
import com.projeto.estoque.repositories.ProductRepository;
import com.projeto.estoque.repositories.MovementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.Arrays;

@Configuration
@Profile("test")
public class TestConfig implements CommandLineRunner {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private MovementRepository movementRepository;

    @Override
    public void run(String... args) throws Exception {
        Product p1 = new Product(null, "Telefone", 4, Timestamp.from(Instant.parse("2026-02-13T09:30:00Z")), 150.00);
        Product p2 = new Product(null, "Moldem WI-FI", 3, Timestamp.from(Instant.parse("2026-02-12T10:00:00Z")), 78.00);

        productRepository.saveAll(Arrays.asList(p1, p2));

        Movement m1 = new Movement(null, Timestamp.from(Instant.now()), 10, MovementType.ENTRADA, p1);
        Movement m2 = new Movement(null, Timestamp.from(Instant.now()), 5, MovementType.SAIDA, p2);
        Movement m3 = new Movement(null, Timestamp.from(Instant.now()), 2, MovementType.ENTRADA, p2);

        movementRepository.saveAll(Arrays.asList(m1, m2, m3));
    }
}
