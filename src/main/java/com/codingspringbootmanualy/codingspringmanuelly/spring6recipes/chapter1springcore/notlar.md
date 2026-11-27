# 1-4. POJO'ları @Resource ve @Inject Açıklamaları

## Sorun 
Spring'e özgü @Autowired anotasyonu yerine, POJO'ları otomatik bağlama yoluyla referans vermek için Java standart
@Resource ve @Inject anotasyonlarını kullanmak istiyorsunuz.

## Çözüm
Java platformu için JSR-250 veya Common Annotations, POJO referanslarını ada göre otomatik bağlamak için
@Resource anotasyonunu tanımlar. Enjeksiyon için JSR-330 veya Standard Annotations, POJO referanslarını türe
göre otomatik bağlamak için @Inject anotasyonunu tanımlar.

## Nasıl Çalışır
### Resource
Varsayılan olarak, @Resource anotasyonu Spring'in @Autowired anotasyonu gibi çalışır ve türe göre otomatik
bağlamayı dener. Temel olarak, @Resource ek açıklaması @Autowired ek açıklaması ile @Qualifier ek açıklamasını bir araya getirmekle
aynı işlevselliği sağlar.

import jakarta.annotation.Resource;

public class Sequence {
@Resource
private PrefixGenerator prefixGenerator;
}
### Inject
@Inject ek
açıklamasıyla ada göre otomatik bağlama yapmanın ilk adımı, hem POJO enjeksiyon sınıfını hem de POJO
enjeksiyon noktasını tanımlamak için özel bir ek açıklama oluşturmaktır.

import jakarta.inject.Inject;
public class Sequence {
@Inject
private PrefixGenerator prefixGenerator;
}

### Anotasyon oluştur(Qualifier kullandıgımıza dikkat edin)
@Qualifier
@Target({ElementType.TYPE, ElementType.FIELD, ElementType.PARAMETER})
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface DatePrefixAnnotation {
}

Özel ek açıklama tamamlandıktan sonra, bean örneğini oluşturan POJO enjeksiyon sınıfını, bu durumda
DatePrefixGenerator sınıfını, işaretlemek gerekir

@DatePrefixAnnotation
public class DatePrefixGenerator implements PrefixGenerator {
}

Son olarak, POJO özniteliği veya enjeksiyon noktası, POJO'yu nitelendirmek ve herhangi bir belirsizliği ortadan kaldırmak
için aynı özel ek açıklama ile işaretlenir.

public class Sequence {
@Inject @DataPrefixAnnotation
private PrefixGenerator prefixGenerator;
}