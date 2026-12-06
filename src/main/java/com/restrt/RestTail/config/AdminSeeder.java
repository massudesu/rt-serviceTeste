package com.restrt.RestTail.config;

import com.restrt.RestTail.entities.Users;
import com.restrt.RestTail.enums.UsersType;
import com.restrt.RestTail.repositories.UsersRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@Order(1)
public class AdminSeeder implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(AdminSeeder.class);

    private final UsersRepository users;
    private final PasswordEncoder passwordEncoder;
    private final String email;
    private final String password;

    public AdminSeeder(UsersRepository users,
                       PasswordEncoder passwordEncoder,
                       @Value("${app.admin.email}") String email,
                       @Value("${app.admin.password:}") String password) {
        this.users = users;
        this.passwordEncoder = passwordEncoder;
        this.email = email;
        this.password = password;
    }

    @Override
    public void run(String... args) {
        if (users.existsByType(UsersType.ADMIN)) {
            return;
        }

        boolean generated = password == null || password.isBlank();
        String rawPassword = generated ? UUID.randomUUID().toString().replace("-", "").substring(0, 16) : password;

        users.save(Users.builder()
                .name("Administrador")
                .email(email.trim().toLowerCase())
                .password(passwordEncoder.encode(rawPassword))
                .phone("(00) 00000-0000")
                .type(UsersType.ADMIN)
                .build());

        if (generated) {
            log.warn("Admin criado: {} | senha gerada: {} (anote agora, ela não será exibida de novo)", email, rawPassword);
        } else {
            log.info("Admin criado: {}", email);
        }
    }
}
