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
import ru.fa.archivenavigator.dto.DocumentCardDto;
import ru.fa.archivenavigator.entity.DocumentCard;
import ru.fa.archivenavigator.mapper.DocumentCardMapper;
import ru.fa.archivenavigator.repository.CaseFileRepository;
import ru.fa.archivenavigator.service.DocumentCardService;

import java.time.LocalDate;
import java.util.UUID;

@Controller
@RequestMapping("/cards")
@RequiredArgsConstructor
public class DocumentCardController {
    private final DocumentCardService documentCardService;
    private final CaseFileRepository caseFileRepository;

    @GetMapping
    public String list(@RequestParam(value = "incoming", required = false) String incoming,
                       @RequestParam(value = "status", required = false) String status,
                       @RequestParam(value = "from", required = false) LocalDate from,
                       @RequestParam(value = "to", required = false) LocalDate to,
                       @RequestParam(value = "page", defaultValue = "0") int page,
                       @RequestParam(value = "sort", defaultValue = "registrationDate") String sort,
                       Model model) {
        Pageable pageable = PageRequest.of(page, 10, Sort.by(sort).descending());
        Page<DocumentCard> cards = documentCardService.search(incoming, status, from, to, pageable);
        model.addAttribute("cards", cards);
        model.addAttribute("incoming", incoming);
        model.addAttribute("status", status);
        model.addAttribute("from", from);
        model.addAttribute("to", to);
        model.addAttribute("sort", sort);
        return "cards/list";
    }

    @GetMapping("/create")
    @PreAuthorize("hasAnyRole('ADMIN','ARCHIVIST')")
    public String createForm(Model model) {
        model.addAttribute("card", new DocumentCardDto());
        model.addAttribute("cases", caseFileRepository.findAll(Sort.by("organization")));
        return "cards/form";
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','ARCHIVIST')")
    public String create(@Valid @ModelAttribute("card") DocumentCardDto dto, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("cases", caseFileRepository.findAll(Sort.by("organization")));
            return "cards/form";
        }
        documentCardService.create(dto);
        return "redirect:/cards";
    }

    @GetMapping("/{id}")
    public String view(@PathVariable UUID id, Model model) {
        DocumentCard card = documentCardService.get(id);
        model.addAttribute("card", card);
        return "cards/view";
    }

    @GetMapping("/{id}/edit")
    @PreAuthorize("hasAnyRole('ADMIN','ARCHIVIST')")
    public String edit(@PathVariable UUID id, Model model) {
        DocumentCard card = documentCardService.get(id);
        model.addAttribute("card", DocumentCardMapper.toDto(card));
        model.addAttribute("cases", caseFileRepository.findAll(Sort.by("organization")));
        return "cards/form";
    }

    @PostMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','ARCHIVIST')")
    public String update(@PathVariable UUID id,
                         @Valid @ModelAttribute("card") DocumentCardDto dto,
                         BindingResult result,
                         Model model) {
        if (result.hasErrors()) {
            model.addAttribute("cases", caseFileRepository.findAll(Sort.by("organization")));
            return "cards/form";
        }
        documentCardService.update(id, dto);
        return "redirect:/cards";
    }

    @PostMapping("/{id}/delete")
    @PreAuthorize("hasAnyRole('ADMIN','ARCHIVIST')")
    public String delete(@PathVariable UUID id) {
        documentCardService.delete(id);
        return "redirect:/cards";
    }
}
