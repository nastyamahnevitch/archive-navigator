package ru.fa.archivenavigator.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.ui.Model;
import org.springframework.validation.BindException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import jakarta.validation.ConstraintViolationException;

@ControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(NotFoundException.class)
    public String handleNotFound(NotFoundException ex, Model model) {
        model.addAttribute("message", ex.getMessage());
        return "error";
    }

    @ExceptionHandler(OperationNotAllowedException.class)
    public String handleOperation(OperationNotAllowedException ex, Model model) {
        model.addAttribute("message", ex.getMessage());
        return "error";
    }

    @ExceptionHandler({ConstraintViolationException.class, BindException.class, DataIntegrityViolationException.class})
    public String handleValidation(Exception ex, Model model) {
        log.warn("Validation error", ex);
        model.addAttribute("message", "Данные не прошли проверку или нарушают ограничения уникальности");
        return "error";
    }

    @ExceptionHandler(AccessDeniedException.class)
    public String handleAccess(AccessDeniedException ex, Model model) {
        model.addAttribute("message", "Недостаточно прав для выполнения операции");
        return "error";
    }

    @ExceptionHandler(Exception.class)
    public String handleOther(Exception ex, Model model) {
        log.error("Unexpected error", ex);
        model.addAttribute("message", "Произошла непредвиденная ошибка. Попробуйте позже.");
        return "error";
    }
}
