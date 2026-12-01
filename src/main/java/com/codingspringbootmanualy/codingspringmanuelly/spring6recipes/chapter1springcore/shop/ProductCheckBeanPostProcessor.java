package com.codingspringbootmanualy.codingspringmanuelly.spring6recipes.chapter1springcore.shop;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;

// Şimdi bir bean son-işleyici uygulamak istediğinizi, ancak yalnızca Product bean örneklerine uygulamak istediğinizi
// varsayalım. Aşağıdaki örnek, tam da bunu yapan başka bir bean son-işleyicidir:

public class ProductCheckBeanPostProcessor implements BeanPostProcessor {
    private static final String MSG =
            "In ProductCheckBeanPostProcessor.%s, processing Product: %s%n";

    public Object postProcessBeforeInitialization(Object bean, String beanName)
            throws BeansException {
        if (bean instanceof Product product) {
            var productName = product.getName();
            System.out.printf(MSG, "postProcessBeforeInitialization", productName);
        }
        return bean;
    }

    public Object postProcessAfterInitialization(Object bean, String beanName)
            throws BeansException {
        if (bean instanceof Product product) {
            var productName = product.getName();
            System.out.printf(MSG, "postProcessAfterInitialization", productName);
        }
        return bean;
    }
}
// Hem postProcessBeforeInitialization() hem de postProcessAfterInitialization() yöntemleri, işlenmekte olan bean'in
// bir örneğini döndürmelidir. Ancak bu aynı zamanda, bean son-işleyicinizde orijinal bean örneğini tamamen yeni bir
// örnekle değiştirebileceğiniz anlamına da gelir.