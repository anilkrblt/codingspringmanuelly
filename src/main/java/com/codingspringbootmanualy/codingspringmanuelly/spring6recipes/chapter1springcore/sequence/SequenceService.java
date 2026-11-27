package com.codingspringbootmanualy.codingspringmanuelly.spring6recipes.chapter1springcore.sequence;

import com.codingspringbootmanualy.codingspringmanuelly.spring6recipes.chapter1springcore.dao.SequenceDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class SequenceService {
    // @Autowired'ı alanlar üzerinde kullanmak önerilen bir uygulama değildir. Genel kural, zorunlu alanlar
    // için yapıcı enjeksiyonu, isteğe bağlı alanlar için ise setter enjeksiyonu kullanmaktır.

    // context içinden otomatik olarak SequenceDao sınıfında bir objeyle eşleştirir (bu noktada SimpleSequenceDao sınıfı)
    @Autowired
    private SequenceDao sequenceDao;

    private PrefixGenerator prefixGenerator;

    //  Spring, türü PrefixGenerator ile uyumlu olan tüm bean'leri tek seferde otomatik bağlar
    //    @Autowired
    //    private PrefixGenerator[] prefixGenerators;

    //    @Autowired
    //    private List<PrefixGenerator> prefixGenerators;
    // <bean adı, bean> olarak tanımlar
    //    @Autowired
    //    private Map<String, PrefixGenerator> prefixGenerators;

    public String generate(String sequenceId) {
        var sequence = sequenceDao.getSequence(sequenceId);
        var value = sequenceDao.getNextValue(sequenceId);
        return sequence.getPrefix() + value + sequence.getSuffix();
    }


    /*
    Varsayılan olarak, @Autowired ile işaretlenen tüm özellikler zorunludur. Spring, bağlanacak eşleşen bir bean
    bulamadığında bir istisna fırlatır. Belirli bir özelliğin isteğe bağlı olmasını istiyorsanız, @Autowired'ın required
    özniteliğini kullanıp false olarak ayarlayabilirsiniz. Ardından, Spring eşleşen bir bean bulamadığında bu özelliği
    ayarlanmamış olarak bırakır*/

    // opsiyonel özellik yöntemleri
    // 1
        @Autowired (required=false)
        public void setPrefixGenerator(@Qualifier("datePrefixGenerator") PrefixGenerator prefixGenerator) {
            this.prefixGenerator = prefixGenerator;
        }

    // 2
    //    @Autowired
    //    public void setPrefixGenerator(Optional<PrefixGenerator> prefixGenerator) {
    //        this.prefixGenerator = prefixGenerator.orElse(null);
    //    }

    // 3
    //    @Autowired
    //    public void setPrefixGenerator(ObjectProvider<PrefixGenerator> prefixGeneratorProvider) {
    //        this.prefixGenerator = prefixGeneratorProvider.getIfUnique();
    //    }

    /*
    Ayrıca @Autowired ek açıklamasını rastgele bir ada ve rastgele sayıda bağımsız değişkene sahip bir yönteme de
    uygulayabilirsiniz; bu durumda Spring, yöntem bağımsız değişkenlerinin her biri için uyumlu türde bir bean
    bağlamaya çalışır*/

    //    @Autowired
    //    public void myOwnCustomInjectionName(PrefixGenerator prefixGenerator) {
    //        this.prefixGenerator = prefixGenerator;
    //    }


    // constructor injection, tek constructor varsa autowired yazmak gerekmez spring kendisi otomatik contexten ekler
    @Autowired
    public SequenceService(SequenceDao sequenceDao) {
        this.sequenceDao = sequenceDao;
    }

}

