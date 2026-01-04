package com.library.management.domain.enums;
/**
 * Kullanici rolleri
 * Sistemdeki farkli yetki seviyelerini tanimlar
 */

public enum Role {

    /**
     * YTonetici-Tumsistem yetkilerine sahip
     * -Kullanici olsturma-silme
     * -Sistem ayarlarini degistirme
     * -Tum raporlara erisim
     */

    ADMIN,

    /**
     * Kutuphaneci -Kitap ve uye yonetimi
     * -Kitap ekleme-silme-duzenleme
     * -Uye ekleme-duzenleme
     * -Odunc alma/iade islemleri
     * -Raporlar goruntulme
     */

    LIBRARIAN,
    /**
     * Uye-Sinirli erisim
     * -Kendi odunc aldigi kitaplari goruntuleme
     * -Kitap arama
     * -Kendi profil bilgilerini goruntuleme
     */

    MEMBER,
    /**
     *
     */
}
