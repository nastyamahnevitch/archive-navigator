package ru.fa.archivenavigator.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.UUID;

@Data
public class DocumentCardDto {
    private UUID id;

    @NotBlank(message = "Входящий номер обязателен")
    private String incomingNumber;

    @NotNull(message = "Дата регистрации обязательна")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate registrationDate;

    @Min(value = 1, message = "Количество страниц должно быть больше 0")
    private Integer pagesCount;

    @NotBlank(message = "Статус обязателен")
    private String status;

    @NotNull(message = "Дело обязательно")
    private UUID caseFileId;

    @Valid
    @NotNull(message = "Документ обязателен")
    private DocumentDto document;
}
