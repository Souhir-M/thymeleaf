package com.example.demo.services;

import com.example.demo.entities.Product;
import com.example.demo.repositories.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductServiceImp implements ProductService {
    private final ProductRepository productRepository;
    private static final int LOW_STOCK_THRESHOLD = 10 ;
    @Autowired
    public ProductServiceImp(ProductRepository productRepository){
        this.productRepository=productRepository;
    }
    @Transactional
    @Override
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    @Transactional
    @Override
    public Optional<Product> findById(Long id) {
        if(id==null || id<=0){
            throw new IllegalArgumentException(("ID de produit invalide"));
        }
        return productRepository.findById(id);
    }
    @Transactional
    @Override
    public List<Product> findByNameContaining(String name) {
        return productRepository.findByNameContainingIgnoreCase(name);
    }

    @Transactional
    @Override
    public List<Product> findLowStockProduct() {
        return productRepository.findByQuantityLessThanEqual(LOW_STOCK_THRESHOLD);
    }

    @Override
    public Product addStock(Long productId, Integer quantity) {
        if(quantity==null || quantity<=0){
            throw new IllegalArgumentException("la quantité a ajouter doit etre positive");
        }
        Product product = productRepository.findById(productId).orElseThrow(() -> new RuntimeException("Produit non trouvé avec l'ID:"+productId));
        int newQuantity = product.getQuantity()+ quantity;
        product.setQuantity(newQuantity);
        return productRepository.save(product);

    }

    @Override
    public Product removeStock(Long productId, Integer quantity) {
        if (quantity == null || quantity  <=0){
            throw new IllegalArgumentException("la quantité a retirer doit etre positive");
        }
        Product product = productRepository.findById(productId).orElseThrow(() -> new RuntimeException("Produit non trouvé avec l'ID :"+productId));
//verification du stock suffisant
        if (product.getQuantity()<quantity){
            throw new RuntimeException(
                    "Stock insuffisant.Disponible:"+product.getQuantity()+",Demandé:" +quantity
            );
        }
//Retrait de la quantité
        int newQuantity = product.getQuantity() - quantity;
        product.setQuantity(newQuantity);
        return productRepository.save(product);

    }
}
