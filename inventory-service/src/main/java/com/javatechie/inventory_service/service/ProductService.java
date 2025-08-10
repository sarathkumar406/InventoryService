package com.javatechie.inventory_service.service;

import com.javatechie.inventory_service.entity.Product;
import com.javatechie.inventory_service.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public List<Product> getProducts(){
        return productRepository.findAll();
    }

    public List<Product> getProductsByCategory(String category){
        return productRepository.findByCategory(category);
    }

    public Optional<Product> getProductById(Integer id) {
        System.out.println("Inside service");
        Optional<Product> product = productRepository.findById(id);
        if(product.isPresent()){
            return Optional.of(product.orElse(null));
        }
        System.out.println(product);
        return product;
    }
}
