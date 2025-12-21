package com.example.getalado.service;

import com.example.getalado.model.Products;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ProductService {

    private final Map<Long, Products> productMap = new HashMap<>();
    private Long nextId = 1L;

    public Products save(Products product) {
        product.setId(nextId++);
        productMap.put(product.getId(), product);
        return product;
    }

    public Optional<Products> update(Long id, Products input) {
        if (!productMap.containsKey(id)) return Optional.empty();
        Products existing = productMap.get(id);
        existing.setId(input.getName());
        existing.setId(input.getPrice());
        return Optional.of(existing);
    }

    public boolean delete(Long id) {
        return productMap.remove(id) != null;
    }
}