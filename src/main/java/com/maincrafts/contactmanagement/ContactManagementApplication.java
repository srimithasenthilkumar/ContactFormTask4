package com.maincrafts.contactmanagement;

import com.maincrafts.contactmanagement.entity.AppUser;
import com.maincrafts.contactmanagement.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class ContactManagementApplication {
    public static void main(String[] args) {
        SpringApplication.run(ContactManagementApplication.class, args);
    }

    @Bean
    CommandLineRunner createInitialAdmin(UserRepository userRepository,
                                         PasswordEncoder passwordEncoder) {
        return args -> {
            if (!userRepository.existsByUsername("admin")) {
                AppUser admin = new AppUser();
                admin.setUsername("admin");
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setRole("ADMIN");
                userRepository.save(admin);
            }
        };
    }
}
