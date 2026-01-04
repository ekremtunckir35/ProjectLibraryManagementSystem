package com.library.management.domain.enums;
/*
Bu enum, audit log (denetim kaydı) için hangi aksiyonların loglandığını belirtir:

CREATE (Oluşturma)
UPDATE (Güncelleme)
DELETE (Silme)
BORROW (Ödünç alma)
RETURN (İade)
LOGIN (Giriş)
LOGOUT (Çıkış)

================
Amaç: Sistemde yapılan kritik işlemleri kaydetmek (Audit Log / Denetim Kaydı)Ne kaydedilir:

Kim? → User
Ne yaptı? → AuditAction (CREATE, UPDATE, DELETE, vb.)
Hangi kayıt? → Entity type + ID
Ne zaman? → Timestamp
Eski değer ne? → JSON
Yeni değer ne? → JSON

*/


/**
 * Denetim kaydı aksiyon tipleri.
 * Sistemde loglanacak işlemleri tanımlar.
 */

public enum AuditAction {

    /**
     * Oluşturma işlemi
     * Örnek: Yeni kitap eklendi, yeni üye kaydedildi
     */
    CREATE,

    /**
     * Güncelleme işlemi
     * Örnek: Kitap bilgileri değiştirildi, üye adresi güncellendi
     */
    UPDATE,


    /**
     * Silme işlemi
     * Örnek: Kitap silindi, üye pasif hale getirildi
     */
    DELETE,

    /**
     * Ödünç alma işlemi
     * Kritik işlem - Mutlaka loglanmalı
     */
    BORROW,

    /**
     * İade işlemi
     * Kritik işlem - Mutlaka loglanmalı
     */
    RETURN,

    /**
     * Kullanıcı giriş işlemi
     * Güvenlik için loglanır
     */
    LOGIN,

    /**
     * Kullanıcı çıkış işlemi
     * Güvenlik için loglanır
     */
    LOGOUT


}
