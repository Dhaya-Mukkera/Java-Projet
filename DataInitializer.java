package com.example.ems.config;

import com.example.ems.model.User;
import com.example.ems.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

/** Creates the default admin account (admin / Admin@123) on first start. */
@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner createAdmin(UserRepository users, PasswordEncoder encoder) {
        return args -> {
            if (users.findByUsername("admin").isEmpty()) {
                users.save(new User("admin", encoder.encode("Admin@123")));
                System.out.println(">>> Default user 'admin' created.");
            }
        };
    }
}
