package ru.fa.archivenavigator.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import ru.fa.archivenavigator.service.DocumentService;

@Controller
@RequiredArgsConstructor
public class StatisticsController {

    private final DocumentService documentService;

    @GetMapping("/statistics")
    public String statistics(Model model) {
        model.addAttribute("title", "Статистика");
        model.addAttribute("senderStats", documentService.getSenderStats());
        return "statistics";
    }
}
