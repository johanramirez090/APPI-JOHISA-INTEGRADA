package com.johisa.api;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.johisa.api.model.Role;
import com.johisa.api.model.User;
import com.johisa.api.repo.UserRepository;

@SpringBootApplication
public class JohisaApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(JohisaApiApplication.class, args);
    }

    @Bean
    CommandLineRunner initAdmin(UserRepository users, PasswordEncoder encoder) {
        return args -> {
            String adminUser = System.getenv().getOrDefault("ADMIN_USER", "admin");
            String adminPass = System.getenv().getOrDefault("ADMIN_PASS", "Admin#123");
            String adminEmail = System.getenv().getOrDefault("ADMIN_EMAIL", "admin@johisa.co");
            if (!users.existsByUsername(adminUser)) {
                User u = new User();
                u.setUsername(adminUser);
                u.setEmail(adminEmail);
                u.setFullName("Administrador");
                u.setPasswordHash(encoder.encode(adminPass));
                u.setRole(Role.ADMIN);
                users.save(u);
                System.out.println("[INIT] Usuario admin creado: " + adminUser);
            }
        };
    }
}
