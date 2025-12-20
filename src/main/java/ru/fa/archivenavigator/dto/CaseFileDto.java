package ru.fa.archivenavigator.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.UUID;

@Data
public class CaseFileDto {
    private UUID id;

    @NotBlank(message = "Организация обязательна")
    private String organization;

    @NotBlank(message = "Название обязательно")
    private String title;

    @NotBlank(message = "Номер дела обязателен")
    private String caseNumber;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate startDate;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate endDate;

    @Size(max = 255, message = "Слишком длинное значение")
    private String storageLocation;
}
