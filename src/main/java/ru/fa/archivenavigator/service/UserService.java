package ru.fa.archivenavigator.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.fa.archivenavigator.dto.UserRegistrationDto;
import ru.fa.archivenavigator.entity.Role;
import ru.fa.archivenavigator.entity.User;
import ru.fa.archivenavigator.exception.NotFoundException;
import ru.fa.archivenavigator.repository.UserRepository;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public Page<User> list(Pageable pageable) {
        return userRepository.findAll(pageable);
    }

    public User get(UUID id) {
        return userRepository.findById(id).orElseThrow(() -> new NotFoundException("Пользователь не найден"));
    }

    @Transactional
    public User register(UserRegistrationDto dto, Role role) {
        User user = User.builder()
                .lastName(dto.getLastName())
                .firstName(dto.getFirstName())
                .middleName(dto.getMiddleName())
                .phone(dto.getPhone())
                .email(dto.getEmail())
                .passwordHash(passwordEncoder.encode(dto.getPassword()))
                .role(role)
                .enabled(true)
                .build();
        log.info("Регистрация пользователя {}", user.getEmail());
        return userRepository.save(user);
    }

    @Transactional
    public User updateRole(UUID id, Role role, boolean enabled) {
        User user = get(id);
        user.setRole(role);
        user.setEnabled(enabled);
        return userRepository.save(user);
    }

    @Transactional
    public void delete(UUID id) {
        userRepository.deleteById(id);
    }
}
