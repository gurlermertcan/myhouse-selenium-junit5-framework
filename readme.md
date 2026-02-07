# E-Commerce Test Automation Project

Selenium WebDriver ve JUnit 5 kullanılarak geliştirilmiş kapsamlı bir e-ticaret test otomasyon projesi.

## 📋 İçindekiler

- [Proje Hakkında](#proje-hakkında)
- [Teknolojiler](#teknolojiler)
- [Proje Yapısı](#proje-yapısı)
- [Kurulum](#kurulum)
- [Testleri Çalıştırma](#testleri-çalıştırma)
- [Konfigürasyon](#konfigürasyon)
- [Sayfa Objeleri](#sayfa-objeleri)
- [Test Senaryoları](#test-senaryoları)
- [Raporlama](#raporlama)
- [Katkıda Bulunma](#katkıda-bulunma)

## 🎯 Proje Hakkında

Bu proje, bir e-ticaret platformunun fonksiyonel testlerini otomatize etmek için geliştirilmiştir. Page Object Model (POM) tasarım deseni kullanılarak oluşturulmuş, bakımı kolay ve ölçeklenebilir bir test otomasyon framework'üdür.

## 🛠 Teknolojiler

- **Java** - Programlama dili
- **Selenium WebDriver** - Web otomasyon aracı
- **JUnit 5** - Test framework'ü
- **Maven** - Proje yönetim aracı
- **Page Object Model** - Tasarım deseni

## 📁 Proje Yapısı

```
com.mert.selenium.junit5
│
├── base/
│   └── BaseTest.java                    # Temel test sınıfı
│
├── config/
│   ├── Config.java                      # Konfigürasyon yönetimi
│   ├── ConfigReader.java                # Konfigürasyon okuyucu
│   ├── ConfigValue.java                 # Konfigürasyon değerleri
│   ├── JavascriptConfig.java            # JavaScript yardımcı metotları
│   └── SeleniumConfig.java              # Selenium ayarları
│
├── data/
│   └── Viewports.java                   # Viewport (ekran boyutu) tanımları
│
├── driver/
│   ├── WebDriverExtension.java          # WebDriver genişletmeleri
│   ├── WebDriverFactory.java            # WebDriver fabrika sınıfı
│   └── WebDriverStore.java              # WebDriver depolama
│
├── listener/
│   ├── TestAfterListener.java           # Test sonrası işlemler
│   ├── TestExceptionListener.java       # Hata yakalama
│   ├── TestListener.java                # Test yaşam döngüsü dinleyicisi
│   ├── TestPlanListener.java            # Test planı dinleyicisi
│   └── TestSuiteListener.java           # Test suite dinleyicisi
│
├── naming/
│   └── TestDisplayNameGenerator.java    # Test adı oluşturucu
│
├── pages/                               # Sayfa Objeleri
│   ├── AccessoriesHomeAccessoriesPage.java
│   ├── AccessoriesStationeryPage.java
│   ├── AllProductsPage.java
│   ├── ArtPage.java
│   ├── BasePage.java
│   ├── CartPage.java
│   ├── ClothesMenPage.java
│   ├── ClothesWomenPage.java
│   ├── OurCompanyAboutUsPage.java
│   ├── OurCompanyContactUsPage.java
│   ├── OurCompanyDeliveryPage.java
│   ├── OurCompanyLegalNoticePage.java
│   ├── OurCompanySecurePaymentPage.java
│   ├── OurCompanyTermsAndConditionsOfUsePage.java
│   ├── ProductsBestSalesPage.java
│   ├── ProductsNewProductsPage.java
│   ├── ProductsPricesDropPage.java
│   ├── SingInPage.java
│   ├── YourAccountAddressesPage.java
│   ├── YourAccountCreditSlipsPage.java
│   ├── YourAccountOrdersPage.java
│   └── YourAccountPersonalInfoPage.java
│
├── style/
│   └── ColorPalette.java                # Renk paleti tanımları
│
├── utils/
│   ├── BrowserUtil.java                 # Tarayıcı yardımcı metotları
│   ├── ExecutionResult.java             # Test sonuç yönetimi
│   ├── Log.java                         # Loglama yardımcısı
│   ├── Screenshots.java                 # Ekran görüntüsü alma
│   └── TextUtil.java                    # Metin işleme yardımcıları
│
└── validation/
    └── Html5ValidationErrorType.java    # HTML5 validasyon hata tipleri
```

## 🚀 Kurulum

### Gereksinimler

- Java 11 veya üzeri
- Maven 3.6 veya üzeri
- Chrome/Firefox/Edge tarayıcı

### Adımlar

1. Projeyi klonlayın:
```bash
git clone <repository-url>
cd selenium-junit5-project
```

2. Maven bağımlılıklarını indirin:
```bash
mvn clean install
```

3. Konfigürasyon dosyasını oluşturun (opsiyonel):
```properties
# config.properties
browser=chrome
headless=false
timeout=10
baseUrl=https://your-ecommerce-site.com
```

## ▶️ Testleri Çalıştırma

### Tüm testleri çalıştırma:
```bash
mvn test
```

### Belirli bir test sınıfını çalıştırma:
```bash
mvn test -Dtest=ClassName
```

### Belirli bir tarayıcıda çalıştırma:
```bash
mvn test -Dbrowser=chrome
```

### Headless modda çalıştırma:
```bash
mvn test -Dheadless=true
```

## ⚙️ Konfigürasyon

Proje, farklı ortamlar ve tarayıcılar için esnek konfigürasyon desteği sunar:

### Tarayıcı Seçenekleri
- Chrome
- Firefox
- Edge

### Konfigürasyon Parametreleri
- **browser**: Kullanılacak tarayıcı
- **headless**: Headless mod (true/false)
- **timeout**: Element bekleme süresi (saniye)
- **baseUrl**: Test edilecek site URL'i
- **screenshotOnFailure**: Hata durumunda ekran görüntüsü al (true/false)

## 📄 Sayfa Objeleri

Proje, Page Object Model (POM) tasarım desenini kullanır. Her sayfa için ayrı bir sınıf oluşturulmuştur:

### Ana Sayfalar
- **BasePage**: Tüm sayfa objelerinin temel sınıfı
- **AllProductsPage**: Tüm ürünler sayfası
- **CartPage**: Alışveriş sepeti sayfası
- **SingInPage**: Giriş sayfası

### Kategori Sayfaları
- **ClothesMenPage**: Erkek giyim
- **ClothesWomenPage**: Kadın giyim
- **AccessoriesHomeAccessoriesPage**: Ev aksesuarları
- **AccessoriesStationeryPage**: Kırtasiye
- **ArtPage**: Sanat ürünleri

### Hesap Sayfaları
- **YourAccountPersonalInfoPage**: Kişisel bilgiler
- **YourAccountAddressesPage**: Adresler
- **YourAccountOrdersPage**: Siparişler
- **YourAccountCreditSlipsPage**: İade fişleri

### Kurumsal Sayfalar
- **OurCompanyAboutUsPage**: Hakkımızda
- **OurCompanyContactUsPage**: İletişim
- **OurCompanyDeliveryPage**: Teslimat bilgileri
- **OurCompanySecurePaymentPage**: Güvenli ödeme
- **OurCompanyTermsAndConditionsOfUsePage**: Kullanım koşulları
- **OurCompanyLegalNoticePage**: Yasal bildirim

## 🧪 Test Senaryoları

Proje, aşağıdaki test senaryolarını kapsar:

### Fonksiyonel Testler
- ✅ Kullanıcı girişi ve kayıt
- ✅ Ürün arama ve filtreleme
- ✅ Sepete ürün ekleme/çıkarma
- ✅ Sipariş oluşturma
- ✅ Ödeme işlemleri
- ✅ Kullanıcı profil yönetimi
- ✅ Adres yönetimi

### UI/UX Testleri
- ✅ Farklı viewport'larda görüntüleme
- ✅ Form validasyonları
- ✅ Responsive tasarım kontrolleri

### Navigasyon Testleri
- ✅ Menü navigasyonu
- ✅ Sayfa geçişleri
- ✅ Breadcrumb kontrolleri

## 📊 Raporlama

### Test Sonuçları
- JUnit 5 raporları otomatik olarak `target/surefire-reports` klasöründe oluşturulur
- Hata durumlarında ekran görüntüleri `screenshots` klasöründe saklanır

### Log Dosyaları
- Test execution logları console ve dosyaya yazılır
- Her test için detaylı adım logları tutulur

## 🎨 Özellikler

### WebDriver Yönetimi
- Otomatik WebDriver başlatma ve kapatma
- Thread-safe WebDriver yönetimi
- Çoklu tarayıcı desteği

### Test Listeners
- Test başlangıç/bitiş dinleyicileri
- Exception yakalama ve loglama
- Otomatik ekran görüntüsü alma

### Utility Fonksiyonları
- Tarayıcı işlemleri (scroll, click, wait)
- Ekran görüntüsü alma
- JavaScript executor
- Text işleme yardımcıları

### Viewport Desteği
- Farklı ekran boyutlarında test
- Responsive tasarım testi
- Mobil simülasyon

## 📝 Best Practices

Bu projede uygulanan best practice'ler:

1. **Page Object Model**: Her sayfa için ayrı sınıf
2. **DRY Principle**: Tekrar eden kod kullanımından kaçınma
3. **Explicit Waits**: Sabit beklemeler yerine dinamik beklemeler
4. **Descriptive Test Names**: Anlamlı test isimleri
5. **Independent Tests**: Birbirinden bağımsız testler
6. **Logging**: Detaylı loglama
7. **Exception Handling**: Hata yönetimi
8. **Configuration Management**: Merkezi konfigürasyon

## 🤝 Katkıda Bulunma

1. Fork yapın
2. Feature branch oluşturun (`git checkout -b feature/AmazingFeature`)
3. Değişikliklerinizi commit edin (`git commit -m 'Add some AmazingFeature'`)
4. Branch'inizi push edin (`git push origin feature/AmazingFeature`)
5. Pull Request oluşturun

## 📧 İletişim

Proje Sahibi: Mert

## 📜 Lisans

Bu proje [Lisans Türü] altında lisanslanmıştır.

---

⭐ Bu projeyi beğendiyseniz yıldız vermeyi unutmayın!