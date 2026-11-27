package com.codingspringbootmanualy.codingspringmanuelly.spring6recipes.chapter1springcore.shop;

public class Disc extends Product {
    private final int capacity;

    public Disc(String name, double price, int capacity) {
        super(name, price);
        this.capacity = capacity;
    }

    public int getCapacity() {
        return capacity;
    }

    @Override
    public String toString() {
        var msg = super.toString() + ", capacity=%dMB";
        return String.format(msg, this.capacity);
    }
}
