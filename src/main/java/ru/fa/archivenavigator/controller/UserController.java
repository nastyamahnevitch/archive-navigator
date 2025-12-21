package ru.fa.archivenavigator.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import ru.fa.archivenavigator.dto.UserRegistrationDto;
import ru.fa.archivenavigator.entity.Role;
import ru.fa.archivenavigator.entity.User;
import ru.fa.archivenavigator.service.UserService;

import java.util.UUID;

@Controller
@RequestMapping("/users")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class UserController {
    private final UserService userService;

    @GetMapping
    public String list(@RequestParam(value = "page", defaultValue = "0") int page, Model model) {
        Pageable pageable = PageRequest.of(page, 10, Sort.by("lastName"));
        Page<User> users = userService.list(pageable);
        model.addAttribute("users", users);
        return "users/list";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("user", new UserRegistrationDto());
        model.addAttribute("roles", Role.values());
        return "users/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("user") UserRegistrationDto dto, BindingResult result, Model model,
                         @RequestParam Role role) {
        if (result.hasErrors()) {
            model.addAttribute("roles", Role.values());
            return "users/form";
        }
        userService.register(dto, role);
        return "redirect:/users";
    }

    @GetMapping("/{id}/edit")
    public String edit(@PathVariable UUID id, Model model) {
        User user = userService.get(id);

        UserRegistrationDto dto = new UserRegistrationDto();
        dto.setFirstName(user.getFirstName());
        dto.setLastName(user.getLastName());
        dto.setMiddleName(user.getMiddleName());
        dto.setPhone(user.getPhone());
        dto.setEmail(user.getEmail());

        model.addAttribute("user", dto);
        model.addAttribute("userId", id);
        model.addAttribute("roles", Role.values());
        model.addAttribute("selectedRole", user.getRole());
        model.addAttribute("enabled", user.isEnabled());
        return "users/edit";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable UUID id, @RequestParam Role role, @RequestParam(defaultValue = "false") boolean enabled) {
        userService.updateRole(id, role, enabled);
        return "redirect:/users";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable UUID id) {
        userService.delete(id);
        return "redirect:/users";
    }
}
