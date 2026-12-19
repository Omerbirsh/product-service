package com.omer.productservice;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {

    @GetMapping("/products/1")
    public Product getProduct() {
        return new Product(1, "Keyboard", 100);
    }

    public record Product(int id, String name, int price) {}
}
