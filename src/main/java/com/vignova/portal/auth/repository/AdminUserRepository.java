package com.vignova.portal.auth.repository;

import com.vignova.portal.auth.model.AdminUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AdminUserRepository extends JpaRepository<AdminUser, Long> {
    Optional<AdminUser> findByEmailAndActiveTrue(String email);
}
