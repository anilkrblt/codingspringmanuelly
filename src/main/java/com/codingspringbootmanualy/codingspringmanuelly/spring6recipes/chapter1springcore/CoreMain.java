package com.codingspringbootmanualy.codingspringmanuelly.spring6recipes.chapter1springcore;

import com.codingspringbootmanualy.codingspringmanuelly.spring6recipes.chapter1springcore.dao.SequenceDao;
import com.codingspringbootmanualy.codingspringmanuelly.spring6recipes.chapter1springcore.shop.Product;
import com.codingspringbootmanualy.codingspringmanuelly.spring6recipes.chapter1springcore.shop.ShopConfiguration;
import com.codingspringbootmanualy.codingspringmanuelly.spring6recipes.chapter1springcore.shop.ShoppingCart;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;

// toplam 137 başlık
// Her paket sınıfını taramak, başlatma sürecini gereksiz yere yavaşlatabilir.
@ComponentScan(
        // Adında Dao veya Service kelimesi geçen tüm sınıfları tespit etme
        includeFilters = {
                @ComponentScan.Filter(
                        type = FilterType.REGEX,
                        pattern = {
                                "com.apress.spring6recipes.sequence.*Dao",
                                "com.apress.spring6recipes.sequence.*Service"})},
        // @Controller notasyonuna sahip sınıfları hariç tutma
        excludeFilters = {
                @ComponentScan.Filter(
                        type = FilterType.ANNOTATION,
                        classes = {org.springframework.stereotype.Controller.class})})
public class CoreMain {
    public static void main(String[] args) {
        instantiateContext();
        getBeanFromContext();

        createBeansWithConstructor();
        resolvePojosFromMultipleLocations();

        singletonScopeVSPrototypeScope();
    }

    private static void singletonScopeVSPrototypeScope() {
        var cfg = ShopConfiguration.class;
        try (var context = new AnnotationConfigApplicationContext(cfg)) {
            var aaa = context.getBean("aaa", Product.class);
            var cdrw = context.getBean("cdrw", Product.class);
            var dvdrw = context.getBean("dvdrw", Product.class);
            var cart1 = context.getBean(ShoppingCart.class);
            cart1.addItem(aaa);
            cart1.addItem(cdrw);
            System.out.println("Shopping cart 1 contains " + cart1.getItems());
            var cart2 = context.getBean(ShoppingCart.class);
            cart2.addItem(dvdrw);
            System.out.println("Shopping cart 2 contains " + cart2.getItems());
        }

        // if scope was singleton
        // Shopping cart 1 contains [AAA 2.5, CD-RW 1.5]
        // Shopping cart 2 contains [AAA 2.5, CD-RW 1.5, DVD-RW 3.0]

        // if scope was prototype
        // Shopping cart 1 contains [AAA 2.5, CD-RW 1.5]
        // Shopping cart 2 contains [DVD-RW 3.0]
    }

    private static void resolvePojosFromMultipleLocations() {
        var cfg = new Class[]{ShopConfiguration.class, SequenceConfiguration.class};
        var context = new AnnotationConfigApplicationContext(cfg);
    }

    private static void createBeansWithConstructor() {
        var cfg = ShopConfiguration.class;
        try (var ctx = new AnnotationConfigApplicationContext(cfg)) {
            var aaa = ctx.getBean("aaa", Product.class);
            var cdrw = ctx.getBean("cdrw", Product.class);
            System.out.println(aaa);
            System.out.println(cdrw);
        }
    }


    private static void getBeanFromContext() {

        var basePackages = "com.apress.spring6recipes.sequence";
        try (var context = new AnnotationConfigApplicationContext(basePackages)) {
            var sequenceDao = context.getBean(SequenceDao.class);
            System.out.println(sequenceDao.getNextValue("IT"));
            System.out.println(sequenceDao.getNextValue("IT"));
        }
    }


    private static void instantiateContext() {
        var cfg = SequenceConfiguration.class;

        try (var ctx = new AnnotationConfigApplicationContext(cfg)) {
            // get bean from application context -> o sınıftan tek bean varsa
            var generator = ctx.getBean(Sequence.class);
            // bean adını kullanarak çağırma
            var generator2 = (Sequence) ctx.getBean("mys1");
            // aynı isimle birden fazla bean varsa
            var generator3 = ctx.getBean("mys1", Sequence.class);

            System.out.println(generator.nextValue());
            System.out.println(generator.nextValue());

            // çıktı
            // 30100000A
            // 30100001A
        }
    }
}
