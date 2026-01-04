package com.library.management.domain.enums;
/**
 * Kitap baskı tipi.
 * Kitabın tekil mi yoksa seri/cilt parçası mı olduğunu belirtir.
 */
public enum EditionType {

    /**
     * Tekil kitap - Tek başına bağımsız eser
     * Örnek: "Suç ve Ceza", "1984", "Tutunamayanlar"
     */
    SINGLE,

    /**
     * Seri/cilt - Birden fazla ciltten oluşan eserin bir parçası
     * Örnek: "Harry Potter - Cilt 1", "Osmanlı Tarihi - Cilt 5"
     * Örnek: "Yüzüklerin Efendisi - İki Kule"
     */
    SERIES_VOLUME

}
