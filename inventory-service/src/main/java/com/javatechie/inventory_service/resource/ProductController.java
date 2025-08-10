package com.javatechie.inventory_service.resource;

import com.javatechie.inventory_service.entity.Product;
import com.javatechie.inventory_service.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.Optional;

@Controller
public class ProductController {
    @Autowired
    private ProductService service;

    @QueryMapping
    public List<Product> getProducts(){
        System.out.println("get all products");
        return service.getProducts();
    }

    @QueryMapping
    public Optional<Product> getProductById(@Argument Integer id){
        System.out.println("get product by Id");
        return service.getProductById(id);
    }

    @QueryMapping
    public List<Product> getProductsByCategory(@Argument String category){
        System.out.println("get products by category");
        return service.getProductsByCategory(category);
    }
}
