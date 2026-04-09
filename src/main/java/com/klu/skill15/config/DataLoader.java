package com.klu.skill15.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.klu.skill15.model.User;   // ✅ CORRECT
import com.klu.skill15.model.Role;   // ✅ CORRECT
import com.klu.skill15.repository.UserRepository;

import org.springframework.security.crypto.password.PasswordEncoder;@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner run(UserRepository repo, PasswordEncoder encoder) {
        return args -> {
            repo.save(new User(null, "admin", encoder.encode("1234"), Role.ADMIN));
            repo.save(new User(null, "emp", encoder.encode("1234"), Role.EMPLOYEE));
        };
    }
}