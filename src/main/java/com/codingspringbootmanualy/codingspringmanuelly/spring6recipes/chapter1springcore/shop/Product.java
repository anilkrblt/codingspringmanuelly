package com.codingspringbootmanualy.codingspringmanuelly.spring6recipes.chapter1springcore.shop;

public abstract class Product {
    private final String name;
    private final double price;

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