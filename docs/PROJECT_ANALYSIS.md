# Project Analysis - Library Management System

## 1) Genel Durum

Bu repo, Spring Boot 3.2.8 + Java 17 tabanlı, erken aşamada bir **kütüphane yönetim sistemi iskeleti** içeriyor.
Mevcut kod tabanı ağırlıklı olarak aşağıdaki katmanları içeriyor:

- Domain enum'ları
- `User` ve `Member` entity'leri
- `JpaRepository` arayüzleri
- Temel uygulama başlangıcı (`@SpringBootApplication`)
- Tek bir `contextLoads` testi

Henüz service/controller/security config gibi uygulamanın iş kurallarını ve API katmanını taşıyan bölümler yok.

---

## 2) Güçlü Yönler

- Teknoloji seçimi güncel ve kurumsal senaryolara uygun (Spring Boot 3, Java 17, JPA, Validation, Security, Actuator).
- `Member` entity'sinde iş kuralı helper metotları (`isMembershipValid`, `getFullName`) düşünülmüş.
- `MembershipType` enum'unda üyelik tipi bazlı varsayılan limit/süre bilgisi var.
- Repository katmanında sık ihtiyaç duyulan finder metotları hazırlanmış.

---

## 3) Tespit Edilen Sorunlar ve Riskler

### 3.1 Domain model / Enum kalitesi

- `BookCopyStatus` enum'unda yazım hataları var:
    - `BORROVED` (muhtemelen `BORROWED` olmalı)
    - `DAMEGED` (muhtemelen `DAMAGED` olmalı)
- `Role` enum'unda son sabitten (`MEMBER`) sonra gereksiz trailing virgül var.
- Bazı enum dosyalarında yorum kalitesi ve Türkçe karakter bozulmaları okunabilirliği düşürüyor.

**Risk:** İsimlendirme hataları API sözleşmelerine, veritabanındaki enum string değerlerine ve frontend eşleşmelerine taşınırsa ileride breaking change maliyeti oluşur.

### 3.2 Entity model doğruluğu

- `User.password_hash` alanında `unique = true` tanımlı; teknik olarak bu yanlış/tehlikeli bir tercih.
  - Aynı hash'e sahip farklı kullanıcılar olabileceğinden unique kısıtı gereksizdir.
- `User` içinde alan adı `accountNonLocked`, column adı ise `account_non_expired`.
  - İsim-semantik uyuşmazlığı bakım maliyetini artırır.
- `Member` içinde `borrowLimit` her zaman set edilmek zorunda; ama `MembershipType` ile otomatik default atama logic'i entity veya servis tarafında standardize edilmemiş.

**Risk:** Veri bütünlüğü ve domain davranışı farklı kod yollarında tutarsız hale gelebilir.

### 3.3 Uygulama başlangıcı / üretim hazırlığı

- `main` metodu içinde `System.out.println` ile enum test çıktısı bırakılmış.
  - Bu kod üretim ortamında gereksiz log gürültüsü oluşturur.

### 3.4 Konfigürasyon ve güvenlik

- `application.yml` içinde veritabanı kullanıcı adı/parolası ve default security user parolası düz metin.
- `jwt.secret` sabit ve repo içinde tutuluyor.
- Log seviyeleri (`org.springframework.security`, `org.hibernate.SQL`, binder TRACE) prod için fazla detaylı.
- `application.yml` içinde `logging.file.name` altında yanlış indent ile ikinci bir `server.port` tanımı görünüyor.

**Risk:** Gizli bilgi yönetimi, performans ve operasyonel güvenlik riskleri.

### 3.5 Test kapsamı

- Test tarafında yalnızca `contextLoads` mevcut.
- Entity iş kuralları (`isMembershipValid`) için unit test yok.
- Repository metotları için DataJpaTest yok.

**Risk:** Refactor/özellik geliştirme sırasında regresyon tespiti zayıf.

---

## 4) Mimarî Olgunluk Değerlendirmesi

Olgunluk seviyesi: **MVP öncesi iskelet (erken geliştirme aşaması)**

Eksik ana parçalar:

- Service katmanı
- Controller/API katmanı
- DTO + mapper yapısı
- Exception handling (`@ControllerAdvice`)
- Security configuration (JWT filter chain, authentication manager vb.)
- Veritabanı migration (Flyway/Liquibase)

---

## 5) Önceliklendirilmiş İyileştirme Planı

### Kısa vade (1-2 gün)

1. Enum yazım hatalarını düzelt (`BORROWED`, `DAMAGED` vb.).
2. `main` içindeki geçici test printlerini kaldır.
3. `application.yml` indent ve yanlış nested `server.port` konfigürasyonunu düzelt.
4. Hassas değerleri environment variable'a taşı (`DB_*`, `JWT_SECRET`, admin credentials).

### Orta vade (3-7 gün)

1. Service katmanını ekle (`MemberService`, `UserService`).
2. REST controller'ları ekle.
3. Validation + global exception handler ekle.
4. `User` alan adları/column semantiğini normalize et.
5. Testleri genişlet:
    - Member business rule unit testleri
    - Repository integration testleri

### Uzun vade

1. Flyway/Liquibase ile şema yönetimi.
2. Audit log entity + interceptor/aspect.
3. Rate limit + brute force koruması.
4. Observability (metrics, health, structured log).

---

## 6) Sonuç

Kod tabanı doğru teknoloji tercihleriyle iyi bir başlangıç yapmış; ancak şu an “domain + repository iskeleti” seviyesinde.
Üretime uygunluk için güvenlik, konfigürasyon hijyeni, katmanlı mimari tamamlama ve test kapsamı tarafında ciddi geliştirme gerekiyor.

