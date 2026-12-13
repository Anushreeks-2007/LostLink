package edu.nie.lostlink.config;

import edu.nie.lostlink.model.UserAccount;
import edu.nie.lostlink.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner seedAdmin(UserRepository users, PasswordEncoder encoder) {
        return args -> {
            if (users.findByEmail("admin@lostlink.local").isEmpty()) {
                UserAccount admin = new UserAccount();
                admin.setName("LostLink Administrator");
                admin.setEmail("admin@lostlink.local");
                admin.setPassword(encoder.encode("LostLink@123"));
                admin.setRole("ADMIN");
                users.save(admin);
            }
        };
    }
}
