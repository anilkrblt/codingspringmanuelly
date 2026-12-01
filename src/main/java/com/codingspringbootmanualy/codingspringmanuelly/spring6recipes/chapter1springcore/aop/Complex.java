package com.codingspringbootmanualy.codingspringmanuelly.spring6recipes.chapter1springcore.aop;

public record Complex(int real, int imaginary) {
    @Override
    public String toString() {
        return "(" + real + " + " + imaginary + "i)";
    }
}