package com.example.demo;

import com.example.demo.entities.Product;
import com.example.demo.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    @Autowired
    private ProductRepository productRepository;
    @Override
    public void run(String... args) throws Exception {
// Add some sample data
        productRepository.save(new Product(null, "Laptop", 999.99, 10));
        productRepository.save(new Product(null, "Mouse", 29.99, 50));
        productRepository.save(new Product(null, "Keyboard", 79.99, 30));
    }
}
