package com.codingspringbootmanualy.codingspringmanuelly.spring6recipes.chapter1springcore.aop;

public class SimpleMaxCalculator implements MaxCalculator {
    @Override
    public double max(double a, double b) {
        var result = Math.max(a, b);
        System.out.printf("max(%f,%f) = %f%n", a,b, result);
        return result;
    }
}