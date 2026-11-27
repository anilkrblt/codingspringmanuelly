package com.codingspringbootmanualy.codingspringmanuelly.spring6recipes.chapter1springcore;

import com.codingspringbootmanualy.codingspringmanuelly.spring6recipes.chapter1springcore.sequence.PrefixGenerator;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.concurrent.atomic.AtomicInteger;

@NoArgsConstructor
public class Sequence {
    private final AtomicInteger counter = new AtomicInteger();
    @Setter
    private String prefix;
    @Setter
    private String suffix;
    private PrefixGenerator prefixGenerator;

    Sequence(String suffix, int count) {
        this.suffix = suffix;
    }


    public void setInitialValue(int value) {
        this.counter.set(value);
    }

    public String nextValue() {
        return this.prefix + this.counter.getAndIncrement() + this.suffix;
    }

    void setPrefixGenerator(PrefixGenerator prefixGenerator) {
        this.prefixGenerator = prefixGenerator;
    }

}
