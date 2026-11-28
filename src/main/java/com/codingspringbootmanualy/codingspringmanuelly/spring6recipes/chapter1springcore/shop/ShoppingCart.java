package com.codingspringbootmanualy.codingspringmanuelly.spring6recipes.chapter1springcore.shop;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Scope("prototype")
@Component
public class ShoppingCart {
    private final List<Product> items = new ArrayList<>();

    public void addItem(Product item) {
        this.items.add(item);
    }

    public List<Product> getItems() {
        return Collections.unmodifiableList(this.items);
    }
}