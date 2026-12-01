package com.codingspringbootmanualy.codingspringmanuelly.spring6recipes.chapter1springcore.shop;

import lombok.Setter;

public abstract class Product {
    private final String name;
    @Setter
    private double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return String.format("%s: name=%s, price=$%.2f",
                getClass().getSimpleName(), name, price);
    }
}