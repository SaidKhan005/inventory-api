package com.example.inventory.product;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class ProductService {
    private final ProductRepository repository;
    public ProductService (ProductRepository repository){
        this.repository = repository;
    }

    public List <Product> getAllProducts(){
        return repository.findAll();
    }
}