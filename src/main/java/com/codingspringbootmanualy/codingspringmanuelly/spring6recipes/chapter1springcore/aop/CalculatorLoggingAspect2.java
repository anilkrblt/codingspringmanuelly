package com.codingspringbootmanualy.codingspringmanuelly.spring6recipes.chapter1springcore.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class CalculatorLoggingAspect2 {
    @Pointcut("execution(* *.*(..))")
    private void loggingOperation() {
    }

    @Before("loggingOperation()")
    public void logBefore(JoinPoint joinPoint) {
    }

    @After("loggingOperation()")
    public void logAfter(JoinPoint joinPoint) {
    }

    @AfterReturning(
            pointcut = "loggingOperation()",
            returning = "result")
    public void logAfterReturning(JoinPoint joinPoint, Object result) {
    }

    @AfterThrowing(
            pointcut = "loggingOperation()",
            throwing = "ex")
    public void logAfterThrowing(JoinPoint joinPoint, IllegalArgumentException ex) {
    }

    @Around("loggingOperation()")
    public Object logAround(ProceedingJoinPoint joinPoint) throws Throwable {
        return null;
    }

//    @Before("com.apress.spring6recipes.calculator.CalculatorPointcuts.loggingOperation()")
//    public void logBefore(JoinPoint joinPoint) {
//    }
}
