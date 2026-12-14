# ParaBank UI Otomasyon Projesi

[![UI Tests](https://github.com/pinartuney/parabank-automation/actions/workflows/tests.yml/badge.svg?branch=main)](https://github.com/pinartuney/parabank-automation/actions/workflows/tests.yml)

[ParaBank](https://parabank.parasoft.com) demo bankacılık sitesi için hazırlanmış arayüz (UI) test otomasyon projesi.
Selenium WebDriver, Cucumber (BDD), JUnit 5 ve Maven kullanılarak geliştirildi.

## Neler test ediliyor?

- **Kayıt:** Her çalıştırmada benzersiz bir kullanıcı adıyla yeni kullanıcı kaydı.
- **Hesap açma:** Kayıtlı kullanıcının yeni bir SAVINGS hesabı açması.
- **Para transferi:** İki hesabın bakiyesi transferden önce ve sonra okunur,
  hesaplanan değerle karşılaştırılır (eski bakiye - tutar, eski bakiye + tutar).
  Senaryo, `Scenario Outline` ile 10, 50 ve 250 tutarlarıyla çalışır.
- **Hatalı giriş (negatif senaryo):** Kayıtlı olmayan, her çalışmada rastgele üretilen
  bir kullanıcı adı ve şifreyle girişin rededildiği ve hata mesajının göründüğü doğrulanır.

## Kullanılan teknolojiler

- Java 21
- Selenium WebDriver
- Cucumber (Gherkin) ve JUnit Platform
- Step sınıfları arasında veri paylaşımı için PicoContainer
- Maven (Surefire eklentisi)

## Proje yapısı

```
src/test
├── java
│   ├── context          ortak test verisi (tarayıcı, kullanıcı adı, bakiyeler)
│   ├── pages            Page Object sınıfları
│   ├── runners          Cucumber çalıştırıcısı
│   └── stepdefinitions  adım tanımları ve hook'lar
└── resources
    └── features         Gherkin senaryo dosyaları
```

## Tasarım kararları

- **Page Object Model:** Locator'lar adım dosyalarında değil, sayfa sınıflarında tutulur
- **Sadece explicit wait:** `Thread.sleep` kullanılmaz
- **Bağımsız testler:** Her senaryo kendi kullanıcısını oluşturur, hazır veriye bağımlı değildir
- **BigDecimal:** Para hesaplarında kuruş farkı olmaması için kullanılır
- **Hata anında ekran görüntüsü:** Başarısız senaryolarda bir hook, görüntüyü `target/screenshots` klasörüne kaydeder

## Nasıl çalıştırılır?

Gereksinimler: JDK 21, Maven, Google Chrome.

```
mvn test -Dtest=RunCucumberTest
```

Etikete (tag) göre çalıştırma:

```
mvn test -Dtest=RunCucumberTest -Dcucumber.filter.tags=@smoke
mvn test -Dtest=RunCucumberTest -Dcucumber.filter.tags=@regression
```

## Bilinen sınırlamalar

ParaBank herkese açık, paylaşılan bir demo sitedir ve davranışı zaman zaman tutarsız olabilir.
Proje geliştirilirken bir gün rastgele bilgilerle girişin kabul edildiği gözlemlendi, ancak 
sonraki 5 denemede aynı davranış tekrarlanamadı. Bu nedenle hatalı giriş testi her çalıştırmada
benzersiz bir kullanıcı adı üretilerek yazıldı. Tüm testler kendi verisini oluşturacak şekilde tasarlandı.

