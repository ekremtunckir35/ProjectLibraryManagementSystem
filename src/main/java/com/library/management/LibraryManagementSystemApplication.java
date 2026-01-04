package com.library.management;

import com.library.management.domain.enums.BookCopyStatus;
import com.library.management.domain.enums.EditionType;
import com.library.management.domain.enums.MembershipType;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LibraryManagementSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(LibraryManagementSystemApplication.class, args);

        // GÜNCEL TEST - 4 üyelik tipi
//

        // GEÇICI TEST
//
        // GEÇICI TEST
        System.out.println("=== BOOK COPY STATUS TEST ===");
        for (BookCopyStatus status : BookCopyStatus.values()) {
            System.out.println("Status: " + status);
        }
        System.out.println("=============================");
    }
}
