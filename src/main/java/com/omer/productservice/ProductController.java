package com.omer.productservice;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.client.RestClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {
    private final RestClient database;

    public ProductController(@Value("${database.service.url:http://localhost:8082}") String url) {
        this.database = RestClient.create(url);
    }

    @GetMapping("/products/1")
    public Product getProduct() {
        return database.get().uri("/products/1").retrieve().body(Product.class);
    }

    public record Product(int id, String name, int price) {
    }
}
