package com.codingspringbootmanualy.codingspringmanuelly.spring6recipes.chapter1springcore.shop;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.support.ReloadableResourceBundleMessageSource;
import org.springframework.core.io.Resource;

import java.util.Map;

// 1-10. Bir Fabrika ile POJO'lar Oluşturma (Static Method, Instance Method, Spring’s FactoryBean)

@PropertySource("classpath:discounts.properties") // dosyayı ekledik
@ComponentScan("com.codingspringbootmanualy.codingspringmanuelly.spring6recipes.chapter1springcore.shop")
@Configuration
public class ShopConfiguration {

    // http://springrecipes.apress.com/shop/banner.txt
    // classpath:com/apress/spring6recipes/shop/banner.txt
    // göreli yol yerine mutlak yol için  file:c:/shop/banner.txt şeklinde yazarız
    @Value("classpath:banner.txt")
    private Resource banner;

    @Bean
    public BannerLoader bannerLoader() {
        return new BannerLoader(banner);
    }

    @Value("$endofyear.discount:0") //  @Value("${key:default_value}") burada : dan sonra default değer gelir
    private double specialEndofyearDiscountField;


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
        return new Disc("DVD-RW", 3.0, 4900);
    }

//    @Bean
//    public DiscountFactoryBean discountFactoryBeanAAA(Battery aaa) {
//        var factory = new DiscountFactoryBean();
//        factory.setProduct(aaa);
//        factory.setDiscount(0.2);
//        return factory;
//    }
//
//    @Bean
//    public DiscountFactoryBean discountFactoryBeanCDRW(Disc cdrw) {
//        var factory = new DiscountFactoryBean();
//        factory.setProduct(cdrw);
//        factory.setDiscount(0.1);
//        return factory;
//    }

    @Bean
    public ProductCreator2 productCreatorFactory() {
        var products = Map.of(
                "aaa", new Battery("AAA", 2.5, true),
                "cdrw", new Disc("CD-RW", 1.5, 700),
                "dvdrw", new Disc("DVD-RW", 3.0, 4700));
        return new ProductCreator2(products);
    }

    @Bean
    public Product aaa(ProductCreator2 productCreator) {
        return productCreator.createProduct("aaa");
    }

    @Bean
    public Product cdrw(ProductCreator2 productCreator) {
        return productCreator.createProduct("cdrw");
    }

    @Bean
    public Product dvdrw(ProductCreator2 productCreator) {
        return productCreator.createProduct("dvdrw");
    }

    @Bean
    public Product aaaa() {
        return ProductCreator.createProduct("aaa");
    }

    @Bean
    public Product cdrww() {
        return ProductCreator.createProduct("cdrw");
    }

    @Bean
    public Product dvdrww() {
        return ProductCreator.createProduct("dvdrw");
    }


    // i18n için
    @Bean
    public ReloadableResourceBundleMessageSource messageSource() {
        var messageSource = new ReloadableResourceBundleMessageSource();
        messageSource.setBasenames("classpath:messages");
        messageSource.setCacheSeconds(1);
        return messageSource;
    }

    // init ve destroy methodu
    @Bean(initMethod = "openFile", destroyMethod = "closeFile")
    public Cashier2 cashier() {
        var path = System.getProperty("java.io.tmpdir") + "/cashier";
        return new Cashier2("checkout", path);
    }
}
