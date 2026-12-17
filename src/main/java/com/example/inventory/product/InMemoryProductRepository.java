package com.example.inventory.product;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Repository;

@Repository
public class InMemoryProductRepository implements ProductRepository {
    private final Map<Long, Product> productMap = new HashMap<>();

    public InMemoryProductRepository(){
        Product p1 = new Product(101L, "SKU-001", "Keyboard" );
        Product p2 = new Product(102L, "SKU-002", "Mouse");
        productMap.put(p1.id(), p1);
        productMap.put(p2.id(), p2);
    }
    @Override
    public List<Product> findAll() {
        return new ArrayList<>(productMap.values());
    }
}