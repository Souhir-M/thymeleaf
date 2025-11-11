package com.example.demo.services;

import com.example.demo.entities.Product;
import com.example.demo.repositories.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public abstract class ProductServiceC {
    @Autowired
    private ProductRepository productRepository;
    public List<Product>getAllProducts(){
        return productRepository.findAll();
    }

    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    @Transactional
    public abstract List<Product> findAll();

    @Transactional
    public abstract Optional<Product> findById(Long id);

    @Transactional
    public abstract List<Product> findByNameContaining(String name);

    @Transactional
    public abstract List<Product> findLowStockProduct();

    public abstract Product addStock(Long productId, Integer quantity);

    public abstract Product removeStock(Long productId, Integer quantity);
}

