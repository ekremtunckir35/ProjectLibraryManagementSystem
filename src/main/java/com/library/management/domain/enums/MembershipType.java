package com.library.management.domain.enums;

/**
 * Üyelik tipleri.
 * Her tip farklı ödünç alma limitleri ve sürelere sahip.
 */
public enum MembershipType {
    /**
     * Öğrenci üyeliği
     */
    STUDENT(3, 14),

    /**
     * Öğretmen üyeliği
     */
    TEACHER(8, 21),

    /**
     * Akademik personel üyeliği
     */
    FACULTY(10, 30),

    /**
     * Halk/Genel üyelik
     */
    PUBLIC(5, 14);

    private final int defaultBorrowLimit;
    private final int defaultLoanDays;

    MembershipType(int defaultBorrowLimit, int defaultLoanDays) {
        this.defaultBorrowLimit = defaultBorrowLimit;
        this.defaultLoanDays = defaultLoanDays;
    }

    public int getDefaultBorrowLimit() {
        return defaultBorrowLimit;
    }

    public int getDefaultLoanDays() {
        return defaultLoanDays;
    }
}
