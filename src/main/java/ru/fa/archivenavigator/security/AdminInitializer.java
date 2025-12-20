package ru.fa.archivenavigator.security;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import ru.fa.archivenavigator.dto.UserRegistrationDto;
import ru.fa.archivenavigator.entity.Role;
import ru.fa.archivenavigator.repository.UserRepository;
import ru.fa.archivenavigator.service.UserService;

@Component
@RequiredArgsConstructor
public class AdminInitializer implements CommandLineRunner {
    private final UserService userService;
    private final UserRepository userRepository;

    @Value("${app.admin.email}")
    private String adminEmail;

    @Value("${app.admin.password}")
    private String adminPassword;

    @Override
    public void run(String... args) {
        if (!userRepository.existsByEmail(adminEmail)) {
            UserRegistrationDto dto = new UserRegistrationDto();
            dto.setEmail(adminEmail);
            dto.setPassword(adminPassword);
            dto.setFirstName("Главный");
            dto.setLastName("Администратор");
            dto.setMiddleName("Системы");
            dto.setPhone("+7 (000) 000-00-00");
            userService.register(dto, Role.ADMIN);
        }
    }
}
