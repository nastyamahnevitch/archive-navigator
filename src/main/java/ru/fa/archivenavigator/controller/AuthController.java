package ru.fa.archivenavigator.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import ru.fa.archivenavigator.dto.UserRegistrationDto;
import ru.fa.archivenavigator.entity.Role;
import ru.fa.archivenavigator.repository.UserRepository;
import ru.fa.archivenavigator.service.UserService;

@Controller
@RequiredArgsConstructor
public class AuthController {
    private final UserService userService;
    private final UserRepository userRepository;

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("user", new UserRegistrationDto());
        return "register";
    }

    @PostMapping("/register")
    public String register(@Valid @ModelAttribute("user") UserRegistrationDto dto, BindingResult result, Model model) {
        if (userRepository.existsByEmail(dto.getEmail())) {
            result.rejectValue("email", "email.exists", "Email уже используется");
        }
        if (result.hasErrors()) {
            return "register";
        }
        userService.register(dto, Role.USER);
        model.addAttribute("message", "Регистрация успешна. Войдите в систему.");
        return "login";
    }
}
