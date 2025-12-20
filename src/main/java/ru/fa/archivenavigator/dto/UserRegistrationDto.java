package ru.fa.archivenavigator.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserRegistrationDto {
    @NotBlank(message = "Фамилия обязательна")
    private String lastName;

    @NotBlank(message = "Имя обязательно")
    private String firstName;

    private String middleName;

    private String phone;

    @Email
    @NotBlank(message = "Email обязателен")
    private String email;

    @Size(min = 8, message = "Пароль должен быть не короче 8 символов")
    private String password;
}
