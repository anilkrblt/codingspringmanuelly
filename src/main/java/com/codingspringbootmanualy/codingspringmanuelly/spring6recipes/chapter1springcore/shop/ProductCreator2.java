package com.codingspringbootmanualy.codingspringmanuelly.spring6recipes.chapter1springcore.shop;

import java.util.Map;

public class ProductCreator2 {
    private final Map<String, Product> products;

    public ProductCreator2(Map<String, Product> products) {
        this.products = products;
    }

    public Product createProduct(String productId) {
        Product product = products.get(productId);
        if (product != null) {
            return product;
        }
        var msg = "Unknown product '" + productId + "'";
        throw new IllegalArgumentException(msg);
    }
}

