package com.vignova.portal.auth.config;

import com.vignova.portal.auth.model.AdminUser;
import com.vignova.portal.auth.model.Role;
import com.vignova.portal.auth.repository.AdminUserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * There is deliberately no public "sign up as admin" endpoint — an
 * open registration endpoint for an account with full admin rights
 * would be a serious hole. Instead, the very first admin account is
 * created from application.properties the first time the app starts
 * against an empty admin_users table. After that, run this backend
 * with vignova.admin.bootstrap-enabled=false (or just leave the seed
 * values as-is; it only ever acts when the table is empty).
 */
@Configuration
public class AdminUserSeeder implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(AdminUserSeeder.class);

    private final AdminUserRepository adminUserRepository;
    private final PasswordEncoder passwordEncoder;
    private final String seedEmail;
    private final String seedPassword;
    private final String seedName;

    public AdminUserSeeder(
            AdminUserRepository adminUserRepository,
            PasswordEncoder passwordEncoder,
            @Value("${vignova.admin.seed-email:}") String seedEmail,
            @Value("${vignova.admin.seed-password:}") String seedPassword,
            @Value("${vignova.admin.seed-name:Founder}") String seedName
    ) {
        this.adminUserRepository = adminUserRepository;
        this.passwordEncoder = passwordEncoder;
        this.seedEmail = seedEmail;
        this.seedPassword = seedPassword;
        this.seedName = seedName;
    }

    @Override
    public void run(String... args) {
        if (adminUserRepository.count() > 0) {
            return; // an admin already exists — never overwrite
        }
        if (seedEmail.isBlank() || seedPassword.isBlank()) {
            log.warn("No admin_users exist yet and vignova.admin.seed-email/seed-password are not set — " +
                    "no admin account was created. Set them in application.properties and restart.");
            return;
        }

        AdminUser admin = new AdminUser(seedEmail, passwordEncoder.encode(seedPassword), seedName, Role.ADMIN);
        adminUserRepository.save(admin);
        log.info("Seeded the first admin account for {}", seedEmail);
    }
}
