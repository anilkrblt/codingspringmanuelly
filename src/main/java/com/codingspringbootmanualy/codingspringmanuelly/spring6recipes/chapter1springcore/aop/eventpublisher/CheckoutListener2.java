package com.codingspringbootmanualy.codingspringmanuelly.spring6recipes.chapter1springcore.aop.eventpublisher;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class CheckoutListener2 {
    @EventListener
    public void onApplicationEvent(CheckoutEvent event) {
// Do anything you like with the checkout time
        System.out.printf("Checkout event [%s]%n", event.getTime());
    }
}
