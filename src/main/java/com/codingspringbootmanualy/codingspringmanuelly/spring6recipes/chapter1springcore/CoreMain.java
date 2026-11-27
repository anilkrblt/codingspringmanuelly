package com.codingspringbootmanualy.codingspringmanuelly.spring6recipes.chapter1springcore;

import com.codingspringbootmanualy.codingspringmanuelly.spring6recipes.chapter1springcore.dao.SequenceDao;
import com.codingspringbootmanualy.codingspringmanuelly.spring6recipes.chapter1springcore.shop.Product;
import com.codingspringbootmanualy.codingspringmanuelly.spring6recipes.chapter1springcore.shop.ShopConfiguration;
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
