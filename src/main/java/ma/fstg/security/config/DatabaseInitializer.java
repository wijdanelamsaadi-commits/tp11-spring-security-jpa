package ma.fstg.security.config;

import ma.fstg.security.entities.Role;
import ma.fstg.security.entities.User;
import ma.fstg.security.repositories.RoleRepository;
import ma.fstg.security.repositories.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class DatabaseInitializer {
    private static final Logger log = LoggerFactory.getLogger(DatabaseInitializer.class);

    @Bean
    CommandLineRunner init(RoleRepository roleRepo,
                           UserRepository userRepo,
                           BCryptPasswordEncoder encoder,
                           @Value("${DEMO_ADMIN_PASSWORD:}") String adminPassword,
                           @Value("${DEMO_USER_PASSWORD:}") String userPassword) {
        return args -> {
            // Eviter les doublons si l'app est relancée
            if (roleRepo.count() > 0) return;

            if (adminPassword.length() < 12 || userPassword.length() < 12
                    || adminPassword.getBytes(java.nio.charset.StandardCharsets.UTF_8).length > 72
                    || userPassword.getBytes(java.nio.charset.StandardCharsets.UTF_8).length > 72
                    || adminPassword.equals(userPassword)) {
                log.info("Skipping demo accounts. Configure two distinct demo passwords before first startup.");
                return;
            }

            Role adminRole = roleRepo.save(new Role(null, "ROLE_ADMIN"));
            Role userRole  = roleRepo.save(new Role(null, "ROLE_USER"));

            User admin = new User(null, "admin", encoder.encode(adminPassword), true,
                    List.of(adminRole, userRole));
            User user  = new User(null, "user",  encoder.encode(userPassword), true,
                    List.of(userRole));

            userRepo.saveAll(List.of(admin, user));

            log.info("Demo admin and user accounts initialized.");
        };
    }
}
