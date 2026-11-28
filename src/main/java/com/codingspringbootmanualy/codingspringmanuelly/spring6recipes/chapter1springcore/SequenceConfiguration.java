package com.codingspringbootmanualy.codingspringmanuelly.spring6recipes.chapter1springcore;

import com.codingspringbootmanualy.codingspringmanuelly.spring6recipes.chapter1springcore.sequence.DatePrefixGenerator;
import com.codingspringbootmanualy.codingspringmanuelly.spring6recipes.chapter1springcore.sequence.PrefixGenerator;
import com.codingspringbootmanualy.codingspringmanuelly.spring6recipes.chapter1springcore.shop.Disc;
import com.codingspringbootmanualy.codingspringmanuelly.spring6recipes.chapter1springcore.shop.Product;
import com.codingspringbootmanualy.codingspringmanuelly.spring6recipes.chapter1springcore.shop.ShopConfiguration;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.DependsOn;
import org.springframework.context.annotation.Import;


@Configuration
@Import(ShopConfiguration.class) // başka konfigürasyon sınıfındaki beanları tek sınıfta toplamak için
public class SequenceConfiguration {

    @Bean
    public Product dvdSeq(@Qualifier("aaa") Product product){
        return product;
    }

    // bean adını belirtebiliriz @Bean(name = "mys1")
    @Bean
    public Sequence sequence() {
        var seqgen = new Sequence();
        seqgen.setPrefix("30");
        seqgen.setSuffix("A");
        seqgen.setInitialValue(100_000);
        return seqgen;
    }

    // spring PrefixGenertor olarak üstteki beanı alttakine enjekte edecektir
    @Bean
    public DatePrefixGenerator datePrefixGenerator() {
        return new DatePrefixGenerator();
        // return new DatePrefixGenerator("yyyyMMdd");
    }

    @Bean
    public Sequence sequenceGenerator(@Qualifier("datePrefixGenerator") PrefixGenerator prefixGenerator) {
        var generator = new Sequence("A", 100000);
        generator.setPrefixGenerator(prefixGenerator);
        return generator;
    }

    @DependsOn("datePrefixGenerator")
    public Sequence sequenceGenerator() {
        return new Sequence("A", 100000);
    }
}
