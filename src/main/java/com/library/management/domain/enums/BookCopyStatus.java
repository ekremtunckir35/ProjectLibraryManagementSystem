package com.library.management.domain.enums;
/*
Amaç: Fiziksel kitap kopyasının mevcut durumunu takip etmek.
fiziksel kitap kopyasının durumunu belirtir:

AVAILABLE (Mevcut)
BORROWED (Ödünçte)
LOST (Kayıp)
DAMAGED (Hasarlı)
RESERVED (Rezerve)
MAINTENANCE (Bakımda)
 */


/**
 * Fiziksel kitap kopyasının durumu.
 * Her kopya bağımsız olarak takip edilir.
 */
public enum BookCopyStatus {

    /**
     * Mevcut - Ödünç alınabilir
     * Kitap rafta, kimse almamış
     */
    AVAILABLE,

    /**
     * Ödünçte - Bir üye kullanıyor
     * Geri gelene kadar başkası alamaz
     */
    BORROVED,

    /**
     * Rezerve - Belirli bir üye için ayrılmış
     * (Gelecek özellik - şimdilik kullanılmayabilir)
     */
    RESERVED,

    /**
     * Kayıp - Bulunamıyor
     * Üye kaybetmiş veya geri getirmemiş
     * Ceza hesaplanır, kopya devre dışı
     */
    LOST,

    /**
     * Hasarlı - Fiziksel hasar var
     * Örnek: Yırtık sayfa, kırık cilt
     * Onarım gerekiyor, geçici olarak ödünç verilemez
     */
    DAMEGED,


    /**
     * Bakımda - İşlem görüyor
     * Örnek: Onarılıyor, yeniden kataloglanıyor
     * Geçici olarak kullanılamaz
     */
    MAINTENANCE


}
