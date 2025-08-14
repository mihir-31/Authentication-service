package com.space.journalApp.config;

import com.space.journalApp.entity.Role;
import com.space.journalApp.entity.User;
import com.space.journalApp.repository.RoleRepository;
import com.space.journalApp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Initialize roles if they don't exist
        if (roleRepository.count() == 0) {
            Role userRole = new Role(Role.ERole.ROLE_USER);
            Role modRole = new Role(Role.ERole.ROLE_MODERATOR);
            Role adminRole = new Role(Role.ERole.ROLE_ADMIN);

            roleRepository.save(userRole);
            roleRepository.save(modRole);
            roleRepository.save(adminRole);

            System.out.println("Roles initialized successfully!");
        }

        // Initialize admin user if it doesn't exist
        if (!userRepository.existsByUsername("admin")) {
            User adminUser = new User();
            adminUser.setUsername("admin");
            adminUser.setEmail("admin@journalapp.com");
            adminUser.setPassword(passwordEncoder.encode("admin123"));
            adminUser.setEnabled(true);

            Set<Role> roles = new HashSet<>();
            Role adminRole = roleRepository.findByName(Role.ERole.ROLE_ADMIN)
                    .orElseThrow(() -> new RuntimeException("Admin role not found"));
            roles.add(adminRole);
            adminUser.setRoles(roles);

            userRepository.save(adminUser);
            System.out.println("Admin user created successfully!");
            System.out.println("Username: admin, Password: admin123");
        }

        // Initialize a test user if it doesn't exist
        if (!userRepository.existsByUsername("user")) {
            User testUser = new User();
            testUser.setUsername("user");
            testUser.setEmail("user@journalapp.com");
            testUser.setPassword(passwordEncoder.encode("user123"));
            testUser.setEnabled(true);

            Set<Role> roles = new HashSet<>();
            Role userRole = roleRepository.findByName(Role.ERole.ROLE_USER)
                    .orElseThrow(() -> new RuntimeException("User role not found"));
            roles.add(userRole);
            testUser.setRoles(roles);

            userRepository.save(testUser);
            System.out.println("Test user created successfully!");
            System.out.println("Username: user, Password: user123");
        }
    }
}

