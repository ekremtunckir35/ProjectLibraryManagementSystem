package com.library.management.repository;

import com.library.management.domain.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * User entity için repository.
 * CRUD operasyonları ve özel sorgular.
 */


@Repository
public interface UserRepository  extends JpaRepository<User, Long> {

    /**
     * Username'e göre user bul (login için)
     */

    Optional<User> findByUsername(String username);

    /**
     * Email'e göre user bul
     */
    Optional<User> findByEmail(String email);


    /**
     * Username var mı kontrol et (kayıt sırasında)
     */
    boolean existsByUsername(String username);


    /**
     * Email var mı kontrol et
     */
    boolean existsByEmail(String email);

}
