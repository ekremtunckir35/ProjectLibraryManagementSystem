package com.library.management.domain.enums;

/*
Bu enum, ödünç alma işleminin durumunu belirtir:

ACTIVE (Devam ediyor)
RETURNED (İade edildi)
OVERDUE (Gecikmiş)
LOST (Kayıp olarak işaretlendi)
 */

/**
 * Ödünç alma işleminin durumu.
 * Bir loan kaydının yaşam döngüsünü takip eder.
 */


public enum LoanStatus {

    /**
     * Aktif - Ödünç alma devam ediyor
     * Kitap henüz iade edilmedi
     * Due date (iade tarihi) henüz geçmedi
     */
    ACTIVE,

    /**
     * İade edildi - İşlem tamamlandı
     * Kitap başarıyla geri getirildi
     * Ceza yoksa loan kapatılır
     */
    RETURNED,

    /**
     * Gecikmiş - İade tarihi geçti
     * Kitap hala üyede, ceza hesaplanıyor
     * Her gün ceza artıyor (daily fine)
     */
    OVERDUE,

    /**
     * Kayıp - Kitap kaybedildi
     * Üye kaybettiğini bildirdi veya çok geç kaldı
     * Maksimum ceza uygulandı
     */
    LOST,


}
