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
bağlamayı dener. Temel olarak, @Resource ek açıklaması @Autowired ek açıklaması ile @Qualifier ek açıklamasını bir araya
getirmekle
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

Son olarak, POJO özniteliği veya enjeksiyon noktası, POJO'yu nitelendirmek ve herhangi bir belirsizliği ortadan
kaldırmak
için aynı özel ek açıklama ile işaretlenir.

public class Sequence {
@Inject @DataPrefixAnnotation
private PrefixGenerator prefixGenerator;
}

@AUTOWIRED, @RESOURCE VEYA @INJECT?
Tarif 1-3 ve 1-4'te gördüğünüz gibi, @Autowired, @Resource ve @Inject ek açıklamaları aynı
sonucu elde edebilir. @Autowired ek açıklaması Spring tabanlı bir çözümdür; @Resource ve
@Inject ek açıklamaları ise Java standardı (yani JSR) tabanlı çözümlerdir. Ad tabanlı otomatik
bağlama yapacaksanız, @Resource ek açıklaması en basit sözdizimini sunar. Sınıf türüne göre
otomatik bağlama için, üç ek açıklamanın tümü de tek bir ek açıklama gerektirdiğinden
kullanımı aynı derecede kolaydır.

1-5. @Scope Ek Açıklaması ile bir POJO'nun Kapsamını Ayarlama

singleton: Her Spring IoC konteyneri için tek bir bean örneği oluşturur
prototype: Her istendiğinde yeni bir bean örneği oluşturur
request: Her HTTP isteği için tek bir bean örneği oluşturur, yalnızca bir web uygulaması bağlamında geçerlidir
session: Her HTTP oturumu için tek bir bean örneği oluşturur, yalnızca bir web uygulaması bağlamında geçerlidir
application: singleton'a benzer ancak bean'i birden çok servlet arasında paylaşılmak üzere ServletContext'e kaydeder
websocket: Bean'e referansı websocket ile ilgili oturum özniteliklerinde saklar