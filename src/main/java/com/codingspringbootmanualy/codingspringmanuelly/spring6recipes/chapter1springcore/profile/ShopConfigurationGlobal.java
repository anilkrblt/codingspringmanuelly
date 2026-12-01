package com.codingspringbootmanualy.codingspringmanuelly.spring6recipes.chapter1springcore.profile;

import com.codingspringbootmanualy.codingspringmanuelly.spring6recipes.chapter1springcore.shop.Cashier2;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("com.codingspringbootmanualy.codingspringmanuelly.spring6recipes.chapter1springcore.shop")
public class ShopConfigurationGlobal {

    @Bean(initMethod = "openFile", destroyMethod = "closeFile")
    public Cashier2 cashier2() {
        var path = System.getProperty("java.io.tmpdir") + "/cashier";
        return new Cashier2("checkout", path);
    }
}