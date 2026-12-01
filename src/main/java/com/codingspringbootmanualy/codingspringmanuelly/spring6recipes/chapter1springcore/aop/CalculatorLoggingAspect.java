package com.codingspringbootmanualy.codingspringmanuelly.spring6recipes.chapter1springcore.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class CalculatorLoggingAspect {
    private final Logger log = LoggerFactory.getLogger(this.getClass());

    @Before("execution(* *.*(..)) && target(target) && args(a,b)")
    public void logParameter(Object target, double a, double b) {
        log.info("Target class : {}" , target.getClass().getName());
        log.info("Arguments : {},{}", a , b);
    }

    @Pointcut("execution(* *.*(..)) && target(target) && args(a,b)")
    public void parameterPointcut(Object target, double a, double b) {}

//    @Before("com.apress.spring6recipes.calculator.CalculatorPointcuts. parameterPointcut(target, a, b)")
//    public void logParameter(Object target, double a, double b) {
//        log.info("Target class : {}" , target.getClass().getName());
//        log.info("Arguments : {},{}", a , b);
//    }

    @Before("execution(* ArithmeticCalculator.add(..))")
    public void logBefore() {
        log.info("The method add() begins");
    }

    @Before("execution(* *.*(..))")
    public void logBefore2(JoinPoint joinPoint) {
        var name = joinPoint.getSignature().getName();
        var args = Arrays.toString(joinPoint.getArgs());
        log.info("The method {}() begins with {} ", name, args);
    }

    @After("execution(* *.*(..))")
    public void logAfter(JoinPoint joinPoint) {
        var name = joinPoint.getSignature().getName();
        log.info("The method {}() ends", name);
    }

    @AfterReturning("execution(* *.*(..))")
    public void logAfterReturning(JoinPoint joinPoint) {
        var name = joinPoint.getSignature().getName();
        log.info("The method {}() has ended.", name);
    }

    @AfterReturning(
            pointcut = "execution(* *.*(..))",
            returning = "result") // burada returning kısmına değişkenin adıyla değerine erişiyoruz
    public void logAfterReturning2(JoinPoint joinPoint, Object result) {
        var name = joinPoint.getSignature().getName();
        log.info("The method {}() ends with {}", name, result);
    }

    @AfterThrowing("execution(* *.*(..))")
    public void logAfterThrowing(JoinPoint joinPoint) {
        var name = joinPoint.getSignature().getName();
        log.error("An exception has been thrown in {}()", name);
    }

    @AfterThrowing(
            pointcut = "execution(* *.*(..))",
            throwing = "ex")
    public void logAfterThrowing(JoinPoint joinPoint, Throwable ex) {
        var name = joinPoint.getSignature().getName();
        log.error("An exception {} has been thrown in {}()", ex, name);
    }

    @AfterThrowing(
            pointcut = "execution(* *.*(..))",
            throwing = "ex")
    public void logAfterThrowing(JoinPoint joinPoint, IllegalArgumentException ex) {
        var args = Arrays.toString(joinPoint.getArgs());
        var name = joinPoint.getSignature().getName();
        log.error("Illegal argument {} in {}()", args, name);
    }

    @Around("execution(* *.*(..))")
    public Object logAround(ProceedingJoinPoint joinPoint) throws Throwable {
        var name = joinPoint.getSignature().getName();
        var args = Arrays.toString(joinPoint.getArgs());
        log.info("The method {}() begins with {}.", name, args);
        try {
            var result = joinPoint.proceed();
            log.info("The method {}() ends with {}.", name, result);
            return result;
        } catch (IllegalArgumentException ex) {
            log.error("Illegal argument {} in {}()", args, name);
            throw ex;
        }
    }

    @Before("execution(* *.*(..))")
    public void logJoinPoint(JoinPoint jp) {
        log.info("Join point kind : {}", jp.getKind());
        log.info("Signature declaring type : {}", jp.getSignature().getDeclaringTypeName());
        log.info("Signature name : {}", jp.getSignature().getName());
        log.info("Arguments : {}", Arrays.toString(jp.getArgs()));
        log.info("Target class : {}", jp.getTarget().getClass().getName());
        log.info("This class : {}", jp.getThis().getClass().getName());
    }

//    Join point kind : method-execution
//    Signature declaring type : com.apress.spring6recipes.calculator.ArithmeticCalculator
//    Signature name : add
//    Arguments : [1.0, 2.0]
//    Target class : com.apress.spring6recipes.calculator.StandardArithmeticCalculator
//    This class : com.sun.proxy.$Proxy6


}