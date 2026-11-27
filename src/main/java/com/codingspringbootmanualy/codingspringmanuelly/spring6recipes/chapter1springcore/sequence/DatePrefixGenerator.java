package com.codingspringbootmanualy.codingspringmanuelly.spring6recipes.chapter1springcore.sequence;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary // default olarak bu beanı bağlamaya yarar (diğer PrefiGeneratorların arasında)
public class DatePrefixGenerator implements PrefixGenerator {
}
