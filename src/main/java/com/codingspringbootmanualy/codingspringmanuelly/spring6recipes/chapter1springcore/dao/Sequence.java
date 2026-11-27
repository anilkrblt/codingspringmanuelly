package com.codingspringbootmanualy.codingspringmanuelly.spring6recipes.chapter1springcore.dao;

import com.codingspringbootmanualy.codingspringmanuelly.spring6recipes.chapter1springcore.sequence.PrefixGenerator;
import lombok.Getter;

@Getter
public class Sequence {
    private final String id;
    private final String prefix;
    private final String suffix;
    private PrefixGenerator prefixGenerator;

    public  Sequence(String id, String prefix, String suffix) {
        this.id = id;
        this.prefix = prefix;
        this.suffix = suffix;
    }

    void setPrefixGenerator(PrefixGenerator prefixGenerator) {
        this.prefixGenerator = prefixGenerator;
    }

}
