package com.example.demo.service;

import com.example.demo.model.Product;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;


@Service
public class ProductService {

    List<Product> products = Arrays.asList(
            new Product(1, "Book", 3000),
            new Product(2, "car", 500),
            new Product(3, "bike", 5000),
            new Product(4, "remote", 1000)
    );

    public List<Product> getProducts() {
        return products;
    }
}
