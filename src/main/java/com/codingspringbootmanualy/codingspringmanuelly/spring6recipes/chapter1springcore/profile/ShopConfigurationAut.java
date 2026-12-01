package com.codingspringbootmanualy.codingspringmanuelly.spring6recipes.chapter1springcore.profile;

import com.codingspringbootmanualy.codingspringmanuelly.spring6recipes.chapter1springcore.shop.Battery;
import com.codingspringbootmanualy.codingspringmanuelly.spring6recipes.chapter1springcore.shop.Disc;
import com.codingspringbootmanualy.codingspringmanuelly.spring6recipes.chapter1springcore.shop.Product;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("autumn")
public class ShopConfigurationAut {
    @Bean
    public Product aaa() {
        return new Battery("AAA", 2.5, true);
    }

    @Bean
    public Product cdrw() {
        return new Disc("CD-RW", 1.5, 700);
    }

    @Bean
    public Product dvdrw() {
        return new Disc("DVD-RW", 3.0, 4700);
    }
}
