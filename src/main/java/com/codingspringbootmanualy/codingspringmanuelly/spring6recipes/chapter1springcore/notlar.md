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

1-6. Harici Kaynaklardan Veri Kullanma (Metin Dosyaları,
XML Dosyaları, Özellik Dosyaları veya Görüntü Dosyaları)
Sorun
Bazen uygulamaların farklı konumlardan (ör. bir dosya sistemi, classpath veya URL) harici kaynakları (ör. metin
dosyaları, XML dosyaları, özellik dosyaları veya görüntü dosyaları) okuması gerekir. Genellikle, kaynakları farklı
konumlardan yüklemek için farklı API'lerle uğraşmanız gerekir.

Çözüm
Spring, bir özellikler dosyasının içeriğini (yani anahtar-değer çiftlerini) bean özelliklerini ayarlamak için yüklemeye
olanak tanıyan bir araç olarak @PropertySource anotasyonunu sunar.
Spring ayrıca, bir kaynak yolu aracılığıyla her tür harici kaynağı almak için birleşik bir Resource arayüzü sağlayan
bir kaynak yükleyici mekanizmasına sahiptir. Farklı konumlardan kaynak yüklemek için bu yola @Value
anotasyonuyla farklı önekler belirtebilirsiniz. Bir dosya sisteminden kaynak yüklemek için file önekini kullanırsınız.
Sınıf yolundan (classpath) kaynak yüklemek için classpath önekini kullanırsınız. Kaynak yolunda bir URL de
belirtebilirsiniz.

Nasıl Çalışır
Bean özelliklerini ayarlamak için bir özellikler dosyasının içeriğini (yani anahtar-değer çiftlerini) okumak üzere
Spring'in
@PropertySource anotasyonunu PropertySourcesPlaceholderConfigurer ile birlikte kullanabilirsiniz. Herhangi bir dosyanın
içeriğini okumak istiyorsanız, @Value anotasyonuyla süslenmiş Spring'in Resource mekanizmasını kullanabilirsiniz.

1-8. POJO Başlatma ve Yok Etmeyi Anotasyonlarla Özelleştirme

Spring, bir Java Config sınıfındaki @Bean tanımının initMethod ve destroyMethod özniteliklerini ayarlayarak
başlatma ve yok etme geri çağırma yöntemlerini tanıyabilir. Alternatif olarak Spring, POJO yöntemleri sırasıyla
@PostConstruct ve @PreDestroy anotasyonlarıyla işaretlenmişse başlatma ve yok etme geri çağırma
yöntemlerini de tanıyabilir. Spring ayrıca @Lazy anotasyonuyla bir beanin oluşturulmasını gerekli olduğu
noktaya kadar geciktirebilir; bu sürece tembel başlatma denir. Spring ayrıca @DependsOn anotasyonuyla
belirli beanlerin diğerlerinden önce başlatılmasını sağlayabilir.

@Lazy ile POJO'lar için Tembel Başlatma Tanımlama
Varsayılan olarak Spring, tüm POJO'larda istekli başlatma gerçekleştirir. Bu, POJO'ların başlangıçta başlatıldığı
anlamına gelir. Ancak belirli durumlarda, POJO başlatma sürecini bir bean gerekli olana kadar ertelemek uygun
olabilir. Başlatmayı ertelemeye "tembel başlatma" denir.
Tembel başlatma, başlangıçta kaynak tüketimi zirvelerini sınırlamaya ve genel sistem kaynaklarından tasarruf
etmeye yardımcı olur. Tembel başlatma, ağır işlemler (örneğin, ağ bağlantıları, dosya işlemleri) gerçekleştiren
POJO'lar için özellikle önemli olabilir. Bir bean'i tembel başlatma ile işaretlemek için bean'i @Lazy ek açıklamasıyla
süslersiniz.

@DependsOn ile POJO'ların Diğer POJO'lardan Önce Başlatılmasını Tanımlayın
Bir uygulamanın POJO sayısı arttıkça, POJO başlatmalarının sayısı da artar. POJO'lar birbirine referans
verdiğinde ve farklı Java yapılandırma sınıflarına dağıldığında bu durum yarış koşulları oluşturabilir. "C" bean'i
"B" bean'indeki ve "F" bean'indeki mantığı gerektirirse ne olur? Eğer "C" bean'i önce algılanırsa ve Spring "B"
bean'ini ve "F" bean'ini başlatmamışsa, tespit edilmesi zor bir hata alırsınız. Belirli POJO'ların diğer POJO'lardan
önce başlatılmasını sağlamak ve başlatma işlemi başarısız olduğunda daha açıklayıcı bir hata almak için
Spring, @DependsOn ek açıklamasını sunar. @DependsOn ek açıklaması, belirli bir bean'in başka bir bean'den
önce başlatılmasını sağlar.

1-9. Her Bean Örneğini İşlemek için bir POJO Oluşturma
Bir bean son işlemcisi yazmak için bir sınıfın BeanPostProcessor'ı uygulaması gerekir. Spring bu sınıfı uygulayan bir
bean algıladığında, postProcessBeforeInitialization() ve postProcessAfterInitialization() yöntemlerini Spring
tarafından yönetilen tüm bean örneklerine uygular. Bir bean'in durumunu incelemek, değiştirmek veya doğrulamak
için bu yöntemlerde istediğiniz herhangi bir mantığı uygulayabilirsiniz

@Component
public class AuditCheckBeanPostProcessor implements BeanPostProcessor {
@Override
public Object postProcessBeforeInitialization(Object bean, String beanName)
throws BeansException {
var msg = "In AuditCheckBeanPostProcessor.postProcessBeforeInitialization, processing
bean type: %s%n";
System.out.printf(msg, bean.getClass().getName());
return bean;
}
@Override
public Object postProcessAfterInitialization(Object bean, String beanName)
throws BeansException {
return bean;
}
}


Bean oluşturma sırasında, Spring IoC kapsayıcısı tüm bean örneklerini tek tek bean son-işleyiciye iletir. Bu, bir bean
son-işleyiciyi yalnızca belirli bean türlerine uygulamak istiyorsanız, bean'leri örnek türlerini kontrol ederek
filtrelemeniz gerektiği anlamına gelir. Bu, mantığı bean'ler arasında daha seçici bir şekilde uygulamanıza olanak tanır.



