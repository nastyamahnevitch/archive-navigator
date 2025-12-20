package ru.fa.archivenavigator.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.UUID;

@Data
public class DocumentDto {
    private UUID id;

    @NotBlank(message = "Отправитель обязателен")
    private String sender;

    @NotBlank(message = "Тип документа обязателен")
    private String docType;

    @NotBlank(message = "Тема обязательна")
    private String subject;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate documentDate;

    private String outgoingNumber;
}
