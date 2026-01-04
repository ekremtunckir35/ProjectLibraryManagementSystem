package com.library.management.repository;

import com.library.management.domain.entity.Member;
import com.library.management.domain.enums.MembershipType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Member entity için repository.
 */

@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {

    /**
     * Email'e göre üye bul
     */
    Optional<Member> findByEmail(String email);


    /**
     * Telefona göre üye bul
     */
    Optional<Member>findByPhone(String phone);


    /**
     * Email var mı kontrol et
     */
    boolean existsByEmail(String email);


    /**
     * Telefon var mı kontrol et
     */
    boolean existsByPhone(String phone);

    /**
     * Aktif üyeleri getir
     */
    List<Member>findByActive(Boolean active);


    /**
     * Üyelik tipine göre filtrele
     */
    List<Member>findByMembershipType(MembershipType membershipType);


    /**
     * User ID'ye göre member bul
     */
    Optional<Member>findByUser_UserId(Long userId);


}
