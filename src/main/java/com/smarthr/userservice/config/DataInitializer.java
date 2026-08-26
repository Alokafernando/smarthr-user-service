package com.smarthr.userservice.config;

import com.smarthr.userservice.entity.Role;
import com.smarthr.userservice.entity.User;
import com.smarthr.userservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (userRepository.count() == 0) {
            log.info("Seeding initial SmartHR RBAC system user accounts...");

            List<User> initialUsers = List.of(
                    User.builder()
                            .username("admin")
                            .email("admin@smarthr.com")
                            .password(passwordEncoder.encode("Admin@123"))
                            .firstName("System")
                            .lastName("Admin")
                            .role(Role.ADMIN)
                            .status("ACTIVE")
                            .build(),
                    User.builder()
                            .username("hrmanager")
                            .email("hrmanager@smarthr.com")
                            .password(passwordEncoder.encode("Manager@123"))
                            .firstName("Chamari")
                            .lastName("Perera")
                            .role(Role.HR_MANAGER)
                            .status("ACTIVE")
                            .build(),
                    User.builder()
                            .username("hrofficer")
                            .email("hrofficer@smarthr.com")
                            .password(passwordEncoder.encode("Officer@123"))
                            .firstName("Kasun")
                            .lastName("Silva")
                            .role(Role.HR_OFFICER)
                            .status("ACTIVE")
                            .build(),
                    User.builder()
                            .username("manager")
                            .email("manager@smarthr.com")
                            .password(passwordEncoder.encode("Manager@123"))
                            .firstName("Nuwan")
                            .lastName("Fernando")
                            .role(Role.MANAGER)
                            .status("ACTIVE")
                            .build(),
                    User.builder()
                            .username("employee")
                            .email("employee@smarthr.com")
                            .password(passwordEncoder.encode("Employee@123"))
                            .firstName("Buddhika")
                            .lastName("Fernando")
                            .role(Role.EMPLOYEE)
                            .status("ACTIVE")
                            .build()
            );

            userRepository.saveAll(initialUsers);
            log.info("SmartHR RBAC role user accounts initialized successfully: admin, hrmanager, hrofficer, manager, employee");
        }
    }
}
