package com.codingspringbootmanualy.codingspringmanuelly.spring6recipes.chapter1springcore.aop;

import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Component
public class CalculatorPointcuts {
    @Pointcut("@annotation(com.codingspringbootmanualy.codingspringmanuelly.spring6recipes.chapter1springcore.aop)")
    public void loggingOperation() {
    }
}