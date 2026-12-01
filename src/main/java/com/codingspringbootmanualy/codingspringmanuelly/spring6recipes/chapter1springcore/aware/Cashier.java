package com.codingspringbootmanualy.codingspringmanuelly.spring6recipes.chapter1springcore.aware;

import org.springframework.beans.factory.BeanNameAware;

public class Cashier implements BeanNameAware {
    private final String path;
    private String fileName;

    public Cashier(String path) {
        this.path = path;
    }

    @Override
    public void setBeanName(String name) {
        this.fileName = name;
    }
}
//Bean adı enjekte edildiğinde, değeri bean adını gerektiren ilgili bir POJO görevini gerçekleştirmek için
//kullanabilirsiniz. Örneğin, bir kasiyerin ödeme verilerini kaydetmek için dosya adını ayarlamak üzere değeri
//        kullanabilirsiniz. Bu şekilde, fileName yapıcı argümanının yapılandırmasını silebilirsiniz:
//@Bean(initMethod = "openFile", destroyMethod = "closeFile")
//public Cashier cashier() {
//    var path = System.getProperty("java.io.tmpdir") + "cashier";
//    var cashier = new Cashier(path);
//    return c1;
//}