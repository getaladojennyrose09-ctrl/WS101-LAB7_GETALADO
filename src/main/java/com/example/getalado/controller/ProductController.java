package com.example.getalado.controller;

import com.example.getalado.service.ProductService;
import org.springframework.stereotype.Controller;

@Controller
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }


    public ProductService getService() {
        return service;
    }
}