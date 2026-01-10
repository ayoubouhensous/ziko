package com.example.product;

import com.example.product.entity.Product;
import com.example.product.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ProductApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProductApplication.class, args);
    }

    @Bean
    CommandLineRunner initDatabase(ProductRepository productRepository) {
        return args -> {
            productRepository.save(new Product(null, "Ordinateur portable", "Laptop puissant", 1200.0, 10));
            productRepository.save(new Product(null, "Smartphone", "Smartphone dernière génération", 800.0, 15));
            productRepository.save(new Product(null, "Clavier mécanique", "Clavier RGB", 120.0, 30));
            productRepository.save(new Product(null, "Souris gaming", "Souris avec DPI ajustable", 60.0, 25));

            System.out.println("Base de données Product initialisée !");
        };
    }

}
