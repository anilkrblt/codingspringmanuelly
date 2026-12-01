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

1-10. Bir Fabrika ile POJO'lar Oluşturma (Statik Yöntem, Örnek
Yöntem, Spring'in FactoryBean'i)

Sorun
Spring IoC kapsayıcısında bir statik fabrika yöntemi veya örnek fabrika yöntemi çağırarak bir POJO örneği
oluşturmak istiyorsunuz. Bu yaklaşımın amacı, nesne oluşturma sürecini sırasıyla ya bir statik yöntemde ya da
başka bir nesne örneğinin bir yönteminde kapsüllemektir. Bir nesne talep eden istemci, oluşturma ayrıntılarını
bilmeden bu yönteme basitçe bir çağrı yapabilir. Spring IoC kapsayıcısında Spring'in fabrika bean'ini kullanarak
bir POJO örneği oluşturmak istiyorsunuz. Fabrika bean'i, IoC kapsayıcısı içinde başka bean'ler oluşturmak için
fabrika görevi gören bir bean'dir. Kavramsal olarak, bir fabrika bean'i bir fabrika yöntemine çok benzer, ancak
bean oluşturma sırasında Spring IoC kapsayıcısı tarafından tanımlanabilen Spring'e özgü bir bean'dir.
Çözüm
Bir Java yapılandırma sınıfının @Bean tanımı içinde bir statik fabrika yöntemini çağırarak bir POJO oluşturmak
için, statik fabrika yöntemini çağırmak üzere standart Java sözdizimini kullanırsınız. Bir Java yapılandırma sınıfının
@Bean tanımı içinde bir örnek fabrika yöntemini çağırarak bir POJO oluşturmak için, fabrika değerlerini
örneklemek üzere bir POJO ve fabrikaya erişmek için cephe görevi görecek başka bir POJO oluşturursunuz.
Kolaylık sağlamak amacıyla Spring, Spring'in FactoryBean arabirimini genişletmek için AbstractFactoryBean adlı soyut
bir şablon sınıfı sağlar.

1-11. Farklı POJO Kümelerini Yüklemek için Spring
Environments ve Profiles Kullanma

Sorun
Aynı POJO örnekleri veya bean kümesini, farklı uygulama senaryoları için (ör. "production", "development" ve "testing")
farklı örnekleme değerleriyle kullanmak istiyorsunuz.
Çözüm
Birden çok Java yapılandırma sınıfı oluşturun ve POJO örneklerini veya bean'leri bu sınıfların her birinde
gruplandırın. Grubun amacına göre Java yapılandırma sınıfına @Profile ek açıklamasıyla bir profil adı
atayın. Uygulamanın bağlamı için ortamı alın ve belirli bir POJO grubunu yüklemek üzere profili ayarlayın.

-Dspring.profiles.active=winter
Varsayılan profil ayarla
Bir uygulamaya hiçbir profil yüklenmemesi nedeniyle hata oluşma olasılığını önlemek için varsayılan profiller
tanımlayabilirsiniz. Varsayılan profiller yalnızca Spring herhangi bir etkin profil algılayamadığında
kullanılır—önceki yöntemlerden herhangi biriyle tanımlanan: programatik olarak, bir Java çalışma zamanı bayrağı
aracılığıyla veya bir web uygulaması başlatma parametresi aracılığıyla.
Varsayılan profilleri ayarlamak için, etkin profilleri ayarlamak için kullanılan üç yöntemden herhangi birini de
kullanabilirsiniz. Programatik olarak, setActiveProfiles() yerine setDefaultProfiles() yöntemini kullanırsınız ve bir
Java çalışma zamanı bayrağı veya web uygulaması başlatma parametresi aracılığıyla, spring.profiles.active
yerine spring.profiles.default parametresini kullanabilirsiniz.

1-12. POJO'ları Spring'in IoC Kapsayıcı
Kaynaklarından Haberdar Etme
Sorun
İyi tasarlanmış bir bileşenin Spring'in IoC kapsayıcısına doğrudan bağımlılıkları olmaması gerekse de, bazen bean'lerin
kapsayıcının kaynaklarından haberdar olması gerekir.
Çözüm
Bean'leriniz, belirli "aware" (haberdar) arayüzlerini uygulayarak Spring IoC kapsayıcısının kaynaklarından haberdar
olabilir. En yaygın olanları Tablo 1-2'de gösterilmiştir. Spring, bu arayüzleri uygulayan bean'lere ilgili kaynakları bu
arayüzlerde tanımlanan setter yöntemleri aracılığıyla enjekte eder.

1-12. POJO'ları Spring'in IoC Kapsayıcı
Kaynaklarından Haberdar Etme
Sorun
İyi tasarlanmış bir bileşenin Spring'in IoC kapsayıcısına doğrudan bağımlılıkları olmaması gerekse de, bazen bean'lerin
kapsayıcının kaynaklarından haberdar olması gerekir.
Çözüm
Bean'leriniz, belirli "aware" (haberdar) arayüzlerini uygulayarak Spring IoC kapsayıcısının kaynaklarından haberdar
olabilir. En yaygın olanları Tablo 1-2'de gösterilmiştir. Spring, bu arayüzleri uygulayan bean'lere ilgili kaynakları bu
arayüzlerde tanımlanan setter yöntemleri aracılığıyla enjekte eder.

Aware Interface Target Resource Type
BeanNameAware: Örneklerinin IoC konteynerinde yapılandırılmış bean adı

BeanFactoryAware: Geçerli bean fabrikası; bunun aracılığıyla konteynerin hizmetlerini çağırabilirsiniz

ApplicationContextAware: Geçerli uygulama bağlamı; bunun aracılığıyla konteynerin hizmetlerini çağırabilirsiniz

MessageSourceAware: Bir mesaj kaynağı; bunun aracılığıyla metin mesajlarını çözümleyebilirsiniz

ApplicationEventPublisherAware: Bir uygulama olayı yayımcısı; bunun aracılığıyla uygulama olaylarını yayımlayabilirsiniz

ResourceLoaderAware: Bir kaynak yükleyici; bunun aracılığıyla harici kaynakları yükleyebilirsiniz

EnvironmentAware: The org.springframework.core.env.Environment instance associated with the ApplicationContext

EmbeddedValueResolverAware: The StringValueResolver to be used for resolving embedded values (i.e., Spring value
expressions)

LoadTimeWeaverAware: The LoadTimeWeaver instance used when load-time weaving (LTW) is enabled

ApplicationStartupAware: The org.springframework.core.metrics.ApplicationStartup associated with the ApplicationContext

ApplicationContext arayüzü aslında MessageSource, ApplicationEventPublisher ve
ResourcePatternResolver arayüzlerini genişletir; bu nedenle tüm bu hizmetlere erişmek için
yalnızca uygulama bağlamının farkında olmanız gerekir. Ancak en iyi uygulama,
gereksiniminizi karşılayabilecek minimum kapsama sahip bir aware arayüzü seçmektir.

Unutmayın ki bir bean, bir aware arayüzünü uyguladığında Spring'e bağlı hale gelir ve Spring IoC konteyneri
dışında düzgün çalışmaz. Bu nedenle, bu tür tescilli arayüzleri uygulamanın gerekli olup olmadığını dikkatlice
düşünün.
Spring'in daha yeni sürümlerinde, aware arayüzlerini uygulamak kesinlikle gerekli değildir.
Örneğin, ApplicationContext'e erişmek için @Autowired de kullanabilirsiniz. Ancak, bir
çerçeve/kütüphane yazıyorsanız, arayüzleri uygulamak daha iyi olabilir.

1-13. Aspect-Oriented Programming with Annotations

Sorun
Spring ve AspectJ ile yönelimli programlamayı (AOP) kullanmak istiyorsunuz.

Çözüm
Bir Java sınıfını @Aspect notasyonuyla süsleyerek bir aspect tanımlarsınız. Bir sınıftaki yöntemlerin her biri, başka
bir notasyonla bir advice haline gelebilir. Beş tür advice notasyonu kullanabilirsiniz: @Before, @After,
@AfterReturning, @AfterThrowing ve @Around. Bu notasyonlar AspectJ tarafından sağlanır ve bir Spring
uygulaması içinde kullanılmak üzere aspect'ler tanımlamak için kullanılabilir.
Spring IoC konteynerinde notasyon desteğini etkinleştirmek için yapılandırma sınıflarınızdan birine
@EnableAspectJAutoProxy eklemeniz gerekir. AOP'yi uygulamak için Spring proxy'ler oluşturur ve varsayılan olarak
arayüz tabanlı olan JDK dinamik proxy'lerini oluşturur. Arayüzlerin mevcut olmadığı veya bir uygulamanın
tasarımında kullanılmadığı durumlarda, CGLIB'e dayanarak proxy'ler oluşturmak mümkündür. CGLIB'i etkinleştirmek
için @EnableAspectJAutoProxy notasyonunda proxyTargetClass=true özniteliğini ayarlamanız gerekir.

AspectJ beş
tür öğüt ek açıklamasını destekler: @Before, @After, @AfterReturning, @AfterThrowing ve @Around.

Bir pointcut tarafından eşleştirilen yürütme noktalarına join point denir. Bu terimde, bir pointcut bir dizi join
point'i
eşleştiren bir ifadedir; advice ise belirli bir join point'te gerçekleştirilecek eylemdir.
Advice'ınızın mevcut join point'in ayrıntılarına erişebilmesi için advice yönteminizde JoinPoint türünde bir argüman
bildirebilirsiniz. Ardından yöntem adı ve argüman değerleri gibi join point ayrıntılarına erişebilirsiniz. Şimdi, sınıf
adını ve yöntem adını joker karakterlerle değiştirerek pointcut'ınızı tüm yöntemleri eşleştirecek şekilde
genişletebilirsiniz:

@Aspect
@Component
public class CalculatorLoggingAspect {
private Logger log = LoggerFactory.getLogger(this.getClass());
@Before("execution(* *.*(..))")
public void logBefore(JoinPoint joinPoint) {
var name = joinPoint.getSignature().getName();
var args = Arrays.toString(joinPoint.getArgs());
log.info("The method {}() begins with {} ", name , args);
}
}

@After Bildirimi ile Aspect
Bir after bildirimi, @After ile açıklanmış bir yöntemle temsil edilir ve bir join point tamamlandıktan sonra, ister bir
sonuç döndürsün ister anormal bir şekilde istisna fırlatsın, her durumda yürütülür. Aşağıdaki after bildirimi,
hesaplayıcı
yönteminin sona erdiğini günlüğe kaydeder

@AfterReturning Bildirimi ile Aspect
Bir after bildirimi, bir join point normal şekilde dönse de istisna fırlatsa da yürütülür. Günlük kaydını yalnızca bir
join point döndüğünde gerçekleştirmek istiyorsanız, after bildirimini bir after returning bildirimiyle değiştirmelisiniz

@Around Önerisi ile Aspect
Son öneri türü, around önerisidir. Tüm öneri türleri arasında en güçlüsüdür. Bir join point üzerinde tam kontrol sağlar,
böylece önceki önerilerin tüm eylemlerini tek bir öneride birleştirebilirsiniz. Hatta orijinal join point yürütmesine ne
zaman ve devam edilip edilmeyeceğini bile kontrol edebilirsiniz.
Aşağıdaki around önerisi, daha önce oluşturduğunuz before, after returning ve after throwing önerilerinin
birleşimidir. Bir around önerisi için join point'in argüman türünün ProceedingJoinPoint olması gerektiğini
unutmayın. Bu, orijinal join point'e ne zaman devam edileceğini kontrol etmenizi sağlayan JoinPoint'in bir
alt arayüzüdür. Süreci devam ettirmek için ProceedingJoinPoint üzerinde proceed() yöntemini çağırmanız
gerekir

Around advice türü, orijinal argüman değerlerini bile değiştirebildiğiniz ve nihai dönüş değerini değiştirebildiğiniz
için çok güçlü ve esnektir. Bu advice türünü büyük bir dikkatle kullanmalısınız, çünkü orijinal join point ile devam
etme çağrısı kolayca unutulabilir.
Bir advice türü seçerken en iyi uygulama, gereksinimlerinizi karşılayabilecek en az güçlü
olanı kullanmaktır.

1-14. Accessing the Join Point Information

Sorun
AOP'de bir advice, join point adı verilen farklı program yürütme noktalarına uygulanır. Bir advice'ın doğru eylemi
gerçekleştirmesi için genellikle join point'ler hakkında ayrıntılı bilgiye ihtiyacı vardır.

Çözüm
Bir advice, advice yöntemi imzasında org.aspectj.lang.JoinPoint türünde bir argüman bildirerek geçerli join point
bilgisine erişebilir.

Nasıl Çalışır
Örneğin, aşağıdaki advice aracılığıyla join point bilgisine erişebilirsiniz. Bilgiler join point türünü (Spring AOP'de
yalnızca yöntem yürütme), yöntem imzasını (bildiren tür ve yöntem adı) ve argüman değerlerini, ayrıca hedef
nesneyi ve proxy nesnesini içerir

1-15. @Order Ek Açıklamasıyla Aspect Önceliğini
Belirtme
Sorun
Aynı join point'e birden fazla aspect uygulandığında, açıkça belirtmediğiniz sürece aspect'lerin önceliği
tanımsızdır.
Çözüm
Aspect'lerin önceliği, Ordered arayüzü uygulanarak veya @Order ek açıklaması kullanılarak belirtilebilir.

1-16. Aspect Pointcut Tanımları...
Sorun
Aspect yazarken, bir pointcut ifadesini doğrudan bir advice anotasyonuna gömebilirsiniz. Aynı pointcut ifadesini birden
çok kez gömmek zorunda kalmadan birden çok advice içinde kullanmak istiyorsunuz.
Çözüm
Birden çok advice içinde yeniden kullanılmak üzere bir pointcut'ı bağımsız olarak tanımlamak için @Pointcut anotasyonunu
kullanabilirsiniz.

1-17. AspectJ Pointcut İfadeleri Yazma
Sorun
Kesişen ilgiler, join point adı verilen farklı program yürütme noktalarında ortaya çıkabilir.
Join point çeşitliliği nedeniyle, bunları eşleştirmeye yardımcı olacak güçlü bir ifade diline (EL) ihtiyacınız vardır.
Çözüm
AspectJ pointcut dili, çeşitli join point türlerini eşleştirebilen güçlü bir ifade dilidir. Ancak Spring AOP, yalnızca
IoC konteynerinde bildirilen bean'ler için metot yürütme join point'lerini destekler. Bu nedenle, bu tarifte
yalnızca Spring AOP tarafından desteklenen pointcut ifadeleri sunulmuştur. AspectJ pointcut dilinin tam
açıklaması için lütfen AspectJ'nin web sitesinde (www.eclipse.org/aspectj/) bulunan AspectJ programlama
kılavuzuna başvurun. Spring AOP, pointcut tanımı için AspectJ pointcut dilini kullanır ve pointcut ifadelerini
AspectJ tarafından sağlanan bir kütüphane kullanarak çalışma zamanında yorumlar. Spring AOP için AspectJ
pointcut ifadeleri yazarken, Spring AOP'nin yalnızca IoC konteynerindeki bean'ler için metot yürütme join
point'lerini desteklediğini unutmamalısınız. Bu kapsam dışında bir pointcut ifadesi kullanırsanız, bir
IllegalArgumentException fırlatılır.
Nasıl Çalışır
Metot İmzası Kalıpları
En tipik pointcut ifadeleri, bir dizi metodu imzalarına göre eşleştirmek için kullanılır. Örneğin, aşağıdaki pointcut
ifadesi ArithmeticCalculator arayüzünde bildirilen tüm metotları eşleştirir. Baştaki joker karakter, herhangi bir
değiştiriciye (public, protected ve private) ve herhangi bir dönüş türüne sahip metotları eşleştirir. Argüman
listesindeki iki nokta, herhangi sayıda argümanı eşleştirir:
execution(* com.apress.spring6recipes.calculator.ArithmeticCalculator.*(..))

Hedef sınıf veya arayüz, aspekt ile aynı pakette yer alıyorsa paket adını atlayabilirsiniz:
execution(* ArithmeticCalculator.*(..))
Aşağıdaki pointcut ifadesi, ArithmeticCalculator arayüzünde bildirilen tüm genel yöntemlerle
eşleşir:
execution(public * ArithmeticCalculator.*(..))
Yöntem dönüş türünü de kısıtlayabilirsiniz. Örneğin, aşağıdaki pointcut, double sayı döndüren yöntemlerle eşleşir:
execution(public double ArithmeticCalculator.*(..))
Yöntemlerin bağımsız değişken listesi de kısıtlanabilir. Örneğin, aşağıdaki pointcut, ilk bağımsız değişkeni ilkel
double türünde olan yöntemlerle eşleşir. İki nokta ise herhangi sayıda izleyen bağımsız değişkenle eşleşir:
execution(public double ArithmeticCalculator.*(double, ..))
Ya da pointcut'un eşleşmesi için yöntem imzasındaki tüm bağımsız değişken türlerini belirtebilirsiniz:
execution(public double ArithmeticCalculator.*(double, double))
AspectJ pointcut dili çeşitli join point'lerle eşleşmede güçlü olsa da, bazen eşleştirmek istediğiniz yöntemler için
herhangi bir ortak özellik (ör. değiştiriciler, dönüş türleri, yöntem adı kalıpları veya bağımsız değişkenler)
bulamayabilirsiniz. Bu gibi durumlarda, onlar için özel bir ek açıklama sağlamayı düşünebilirsiniz. Örneğin,
aşağıdaki işaretleyici ek açıklamayı tanımlayabilirsiniz. Bu ek açıklama hem yöntem düzeyine hem de tür
düzeyine uygulanabilir

Tür İmzası Kalıpları
Bir başka pointcut ifadesi türü, belirli türler içindeki tüm join point'lerle eşleşir. Spring AOP'ye uygulandığında,
bu pointcut'ların kapsamı türler içindeki tüm yöntem yürütmeleriyle eşleşecek şekilde daraltılır. Örneğin,
aşağıdaki pointcut com.apress.spring6recipes.calculator paketi içindeki tüm yöntem yürütme join point'leriyle
eşleşir:
within(com.apress.spring6recipes.calculator.*)
Bir paket ve alt paketi içindeki join point'lerle eşleşmek için joker karakterden önce bir nokta daha eklemeniz gerekir:
within(com.apress.spring6recipes.calculator..*)
Aşağıdaki pointcut ifadesi belirli bir sınıf içindeki yöntem yürütme join point'leriyle eşleşir:
within(com.apress.spring6recipes.calculator.StandardArithmeticCalculator)
Yine, hedef sınıf bu aspect ile aynı pakette bulunuyorsa paket adı atlanabilir:
within(StandardArithmeticCalculator)
Artı işareti ekleyerek ArithmeticCalculator arayüzünü uygulayan tüm sınıflar içindeki yöntem yürütme
join point'leriyle eşleşebilirsiniz:
within(ArithmeticCalculator+)

Özel @LoggingRequired anotasyonu, daha önce gösterildiği gibi sınıf veya yöntem düzeyinde uygulanabilir:
package com.apress.spring6recipes.calculator;
@LoggingRequired
public class StandardArithmeticCalculator implements ArithmeticCalculator {}
Ve ardından, @Pointcut anotasyonundaki @within anahtar sözcüğünü kullanarak @LoggingRequired ile
anotasyonlanmış sınıflar veya yöntemler içindeki birleşim noktalarını eşleştirebilirsiniz:
@Pointcut("@within(com.apress.spring6recipes.calculator.LoggingRequired)")
public void loggingOperation() {}
within, @within ve @annotation ifadelerini fark etmiş olabilirsiniz. Birçok pointcut ifadesi için,
başında @ olan ve olmayan bir anahtar sözcük vardır. Aradaki fark, @ olmayanın normal bir
AspectJ ifadesi olması ve eşleşen paket ve sınıf adlarına uygulanmasıdır. @ olan ise anotasyonlara
uygulanır. Yani belirli bir anotasyonla anotasyonlanmış bir sınıftaki bir şeyi eşleştirmek
istiyorsanız @within kullanmalısınız; bir sınıfı eşleştirmek istiyorsanız within kullanmalısınız.
Pointcut İfadelerini Birleştirme
AspectJ'de pointcut ifadeleri && (ve), || (veya) ve ! (değil) operatörleriyle birleştirilebilir. Örneğin, aşağıdaki
pointcut, ArithmeticCalculator veya UnitCalculator arayüzünü uygulayan sınıflar içindeki birleşim noktalarını
eşleştirir:
within(ArithmeticCalculator+) || within(UnitCalculator+)
Bu operatörlerin işlenenleri herhangi bir pointcut ifadesi veya diğer pointcut'lara yapılan başvurular olabilir:
package com.apress.spring6recipes.calculator;
import org.aspectj.lang.annotation.Pointcut;
public class CalculatorPointcuts {
@Pointcut("within(com.apress.spring6recipes.calculator.ArithmeticCalculator+)")
public void arithmeticOperation() {}
@Pointcut("within(com.apress.spring6recipes.calculator.UnitCalculator+)")
public void unitOperation() {}
@Pointcut("arithmeticOperation() || unitOperation()")
public void loggingOperation() {}
}

1-18. POJO'lar için AOP Tanıtımları
Sorun
Bazen ortak bir davranışı paylaşan bir grup sınıfınız olabilir. OOP'de bunlar aynı temel sınıfı
genişletmeli veya aynı arayüzü uygulamalıdır. Bu sorun aslında AOP ile modülerleştirilebilen kesişen
bir ilgidir. Ayrıca, Java'nın tek kalıtım mekanizması bir sınıfın en fazla bir temel sınıfı genişletmesine
izin verir. Bu nedenle, davranışları aynı anda birden fazla uygulama sınıfından miras alamazsınız.
Çözüm
Tanıtım, AOP'de özel bir öğüt türüdür. Nesnelerin, o arayüz için bir uygulama sınıfı sağlayarak bir arayüzü dinamik
olarak uygulamasına olanak tanır. Sanki nesneler çalışma zamanında bir uygulama sınıfını genişletiyormuş gibi
görünür. Dahası, nesnelerinize aynı anda birden fazla uygulama sınıfıyla birden fazla arayüz tanıtabilirsiniz. Bu,
çoklu kalıtımla aynı etkiyi elde edebilir.

1-19. AOP ile POJO'larınıza Durumlar Ekleyin
Sorun
Bazen, kullanımlarını izlemek için mevcut bir grup nesneye yeni durumlar eklemek isteyebilirsiniz;
örneğin çağrı sayısı, son değiştirilme tarihi vb. Tüm nesnelerin aynı temel sınıfa sahip olması bir çözüm
olmamalıdır. Ancak, aynı sınıf hiyerarşisinde değillerse bu tür durumları farklı sınıflara eklemek zordur.
Çözüm
Nesnelerinize, durum alanını tutan bir uygulama sınıfıyla birlikte yeni bir arabirim ekleyebilirsiniz. Ardından, belirli
bir
koşula göre durumu değiştirmek için başka bir advice yazabilirsiniz.

Nasıl Çalışır
Her hesaplayıcı nesnesinin çağrı sayısını izlemek istediğinizi varsayalım. Orijinal hesaplayıcı sınıflarında sayaç
değerini depolayacak bir alan olmadığından, Spring AOP ile bir tane eklemeniz gerekir. Önce, bir sayacın işlemleri için
bir arabirim oluşturalım

1-20. Spring'de Yükleme Zamanında Dokuma AspectJ Yönleri
Sorun
Spring AOP çerçevesi yalnızca sınırlı türde AspectJ kesişim noktalarını destekler ve yönlerin IoC kapsayıcısında
bildirilen bean'lere uygulanmasına izin verir. Ek kesişim noktası türlerini kullanmak veya yönlerinizi Spring IoC
kapsayıcısı dışında oluşturulan nesnelere uygulamak istiyorsanız, Spring uygulamanızda AspectJ çerçevesini
kullanmanız gerekir.

Çözüm
Dokuma (weaving), aspektlerin hedef nesnelerinize uygulanması sürecidir. Spring AOP ile dokuma, çalışma
zamanında dinamik proxy'ler aracılığıyla gerçekleşir. Buna karşılık, AspectJ çerçevesi hem derleme zamanı hem
de yükleme zamanı dokumasını destekler.
AspectJ derleme zamanı dokuması, ajc adlı özel bir AspectJ derleyicisi aracılığıyla yapılır. Aspektleri Java
kaynak dosyalarınıza dokuyabilir ve dokunmuş ikili sınıf dosyaları üretebilir. Ayrıca aspektleri derlenmiş sınıf
dosyalarınıza veya JAR dosyalarınıza da dokuyabilir. Bu süreç derleme sonrası zaman dokuması olarak bilinir.
Sınıflarınızı Spring IoC konteynerinde bildirmeden önce derleme zamanı ve derleme sonrası zaman dokuması
gerçekleştirebilirsiniz. Spring, dokuma sürecine hiç dahil değildir. Derleme zamanı ve derleme sonrası zaman
dokuması hakkında daha fazla bilgi için lütfen AspectJ belgelerine başvurun.
AspectJ yükleme zamanı dokuması (LTW olarak da bilinir), hedef sınıflar bir sınıf yükleyici tarafından JVM'e
yüklendiğinde
gerçekleşir. Bir sınıfın dokunabilmesi için, hedef sınıfın bayt kodunu geliştirmek üzere özel bir sınıf yükleyici
gereklidir. Hem
AspectJ hem de Spring, sınıf yükleyiciye yükleme zamanı dokuma yeteneği eklemek için yükleme zamanı dokuyucuları
sağlar. Bu yükleme zamanı dokuyucularını etkinleştirmek için yalnızca basit yapılandırmalara ihtiyacınız vardır.
Nasıl Çalışır
Bir Spring uygulamasındaki AspectJ yükleme zamanı dokuma sürecini anlamak için, karmaşık sayılar için bir hesap
makinesi düşünelim. Önce, karmaşık sayıları temsil etmek için Complex kaydını oluşturursunuz

1-21. Spring'de Aspect'leri Yapılandırma
Sorun
AspectJ çerçevesinde kullanılan aspect'ler, AspectJ çerçevesinin kendisi tarafından örneklenir. Bu nedenle, bunları
yapılandırmak için aspect örneklerini AspectJ çerçevesinden almanız gerekir.
Çözüm
Her AspectJ aspect'i, geçerli aspect örneğine erişmenizi sağlayan aspectOf() adlı statik fabrika yöntemine sahip bir
Aspects fabrika sınıfı sağlar. Spring IoC konteynerinde, Aspects.aspectOf(ComplexCachingAspect.class) çağrılarak
bu fabrika yöntemi tarafından oluşturulan bir bean bildirebilirsiniz.
Nasıl Çalışır
Örneğin, ComplexCachingAspect'in önbellek haritasının bir setter yöntemi aracılığıyla önceden
yapılandırılmasına izin verebilirsiniz:
package com.apress.spring6recipes.calculator;
import org.aspectj.lang.annotation.Aspect;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
@Aspect
public class ComplexCachingAspect {
private final Map<String, Complex> cache = new ConcurrentHashMap<>();
public void setCache(Map<String, Complex> cache) {
this.cache.clear();
this.cache.putAll(cache);
}
}
Aspect'i yapılandırmak için, yukarıda bahsedilen Aspects.aspectOf fabrika yöntemini çağıran @Bean ek açıklamalı bir
yöntem oluşturun. Bu size aspect'in örneğini verecektir. Bu örnek de sırasıyla yapılandırılabilir:
package com.apress.spring6recipes.calculator;
import org.aspectj.lang.Aspects;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import java.util.concurrent.ConcurrentHashMap;
@Configuration
@ComponentScan
public class CalculatorConfiguration {
@Bean
public ComplexCachingAspect complexCachingAspect() {
var cache = new ConcurrentHashMap<String, Complex>();
cache.put("2,3", new Complex(2, 3));
cache.put("3,5", new Complex(3, 5));
var complexCachingAspect = Aspects.aspectOf(ComplexCachingAspect.class);
complexCachingAspect.setCache(cache);
return complexCachingAspect;
}
}
Uygulamayı çalıştırmak için AspectJ'nin weaver'ını kullanırsınız:
java -javaagent:lib/aspectjweaver-1.9.19.jar -jar recipe_1_21-6.0.0-all.jar


1-22. AOP ile Etki Alanı Nesnelerine POJO Enjekte Etme
Sorun
Spring IoC kapsayıcısında tanımlanan bean'ler, Spring'in bağımlılık enjeksiyonu yeteneği aracılığıyla
birbirlerine bağlanabilir. Ancak, Spring IoC kapsayıcısının dışında oluşturulan nesneler, yapılandırma
yoluyla kendilerini Spring bean'lerine bağlayamaz. Bağlama işlemini programlama koduyla manuel olarak
yapmanız gerekir.
Çözüm
Spring IoC kapsayıcısının dışında oluşturulan nesneler genellikle etki alanı nesneleridir. Bunlar sıklıkla new operatörü
kullanılarak veya veritabanı sorgularının sonuçlarından oluşturulur. Spring'in dışında oluşturulan etki alanı nesnelerine bir
Spring bean'i enjekte etmek için AOP'nin yardımına ihtiyacınız vardır. Aslında, Spring bean'lerinin enjeksiyonu da bir tür
kesişen ilgidir. Etki alanı nesneleri Spring tarafından oluşturulmadığından, enjeksiyon için Spring AOP'yi kullanamazsınız.
Spring, bu amaç için özelleştirilmiş bir AspectJ aspect'i sağlar. Bu aspect'i AspectJ çerçevesinde etkinleştirebilirsiniz.
Nasıl Çalışır
Karmaşık sayıları biçimlendirmek için genel bir biçimlendiriciniz olduğunu varsayalım. Bu biçimlendirici, biçimlendirme
için bir desen kabul eder ve bir POJO örneği oluşturmak için standart @Component ek açıklamasını kullanır


1-24. POJO'lar Arasında Uygulama Olaylarını İletin
Sorun
POJO'lar arasındaki tipik bir iletişimde, göndericinin bir yöntemi çağırmak için alıcıyı bulması gerekir. Bu durumda,
gönderici POJO alıcı bileşenin farkında olmalıdır. Bu tür bir iletişim doğrudan ve basittir, ancak gönderici ve alıcı
POJO'lar sıkı sıkıya bağlıdır.
Bir IoC kapsayıcısı kullanırken, POJO'lar uygulama yerine arayüz aracılığıyla iletişim kurabilir. Bu iletişim modeli
bağlaşımı azaltmaya yardımcı olur. Ancak, yalnızca bir gönderici bileşenin bir alıcıyla iletişim kurması gerektiğinde
verimlidir. Bir göndericinin birden çok alıcıyla iletişim kurması gerektiğinde, alıcıları tek tek çağırması gerekir.

Çözüm
Spring'in uygulama bağlamı, bean'leri arasında olay tabanlı iletişimi destekler. Olay tabanlı iletişim
modelinde, gönderen POJO, alıcının kim olduğunu bilmeden yalnızca bir olay yayımlar, çünkü aslında
birden fazla alıcı olabilir. Ayrıca alıcı, olayı kimin yayımladığını bilmek zorunda değildir. Aynı anda farklı
gönderenlerden gelen birden çok olayı dinleyebilir. Bu şekilde gönderen ve alıcı bileşenler gevşek bağlıdır.
Geleneksel olarak, olayları dinlemek için bir bean'in ApplicationListener arayüzünü uygulaması ve tür
parametresini belirterek bildirim almak istediği olay türünü belirtmesi gerekir, yani
ApplicationListener<CheckoutEvent>. Bu tür dinleyiciler yalnızca ApplicationEvent'ten türeyen olayları
dinleyebilir, çünkü ApplicationListener arayüzünün tür imzası budur.
Bir olay yayımlamak için bir bean'in ApplicationEventPublisher'a erişmesi ve bir olay göndermek için
publishEvent yöntemini çağırması gerekir. ApplicationEventPublisher'a erişmek için bir sınıf ya
ApplicationEventPublisherAware'i uygulayabilir ya da ApplicationEventPublisher türündeki bir alanda
@Autowired kullanabilir.
Nasıl Çalışır
ApplicationEvent ile Olay Tanımlayın
Olay tabanlı iletişimi etkinleştirmenin ilk adımı olayı tanımlamaktır. Bir kasiyer bean'inin alışveriş sepeti ödeme
işleminden geçtikten sonra bir CheckoutEvent yayımlamasını istediğinizi varsayalım. Bu olay bir ödeme zamanı
özelliği içerir:
package com.apress.spring6recipes.shop;
import org.springframework.context.ApplicationEvent;
import java.time.LocalDateTime;
@SuppressWarnings("serial")
public class CheckoutEvent extends ApplicationEvent {
private final ShoppingCart cart;
private final LocalDateTime time;
public CheckoutEvent(ShoppingCart cart, LocalDateTime time) {
super(cart);
this.cart = cart;
this.time = time;
}
public ShoppingCart getCart() {
return cart;
}
public LocalDateTime getTime() {
return this.time;
}
}