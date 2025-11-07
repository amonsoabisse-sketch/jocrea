/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.jocrea.jocrea.config;

/**
 *
 * @author H
 */




import com.jocrea.jocrea.models.User;
import com.jocrea.jocrea.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(UserRepository userRepository) {
        return args -> {
            if (userRepository.findByUsername("root") == null) {
                // 🔐 Encodage du mot de passe
                BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
                String hashedPassword = encoder.encode("2020");

                // 👤 Création de l’utilisateur root
                User admin = new User("root", hashedPassword, "ADMIN");
                userRepository.save(admin);

                System.out.println("✅ Utilisateur 'root' inséré avec succès !");
            } else {
                System.out.println("ℹ️ L'utilisateur 'root' existe déjà.");
            }
        };
    }
}
