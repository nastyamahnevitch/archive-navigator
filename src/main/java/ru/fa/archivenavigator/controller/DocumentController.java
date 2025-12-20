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
import ru.fa.archivenavigator.dto.DocumentDto;
import ru.fa.archivenavigator.entity.Document;
import ru.fa.archivenavigator.mapper.DocumentMapper;
import ru.fa.archivenavigator.service.DocumentService;

import java.util.UUID;

@Controller
@RequestMapping("/documents")
@RequiredArgsConstructor
public class DocumentController {
    private final DocumentService documentService;

    @GetMapping
    public String list(@RequestParam(value = "q", required = false) String query,
                       @RequestParam(value = "page", defaultValue = "0") int page,
                       @RequestParam(value = "sort", defaultValue = "sender") String sort,
                       Model model) {
        Pageable pageable = PageRequest.of(page, 10, Sort.by(sort).ascending());
        Page<Document> documents = documentService.search(query, pageable);
        model.addAttribute("documents", documents);
        model.addAttribute("query", query);
        model.addAttribute("sort", sort);
        return "documents/list";
    }

    @GetMapping("/create")
    @PreAuthorize("hasAnyRole('ADMIN','ARCHIVIST')")
    public String createForm(Model model) {
        model.addAttribute("document", new DocumentDto());
        return "documents/form";
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','ARCHIVIST')")
    public String create(@Valid @ModelAttribute("document") DocumentDto dto, BindingResult result) {
        if (result.hasErrors()) {
            return "documents/form";
        }
        documentService.create(dto);
        return "redirect:/documents";
    }

    @GetMapping("/{id}/edit")
    @PreAuthorize("hasAnyRole('ADMIN','ARCHIVIST')")
    public String edit(@PathVariable UUID id, Model model) {
        Document document = documentService.get(id);
        model.addAttribute("document", DocumentMapper.toDto(document));
        return "documents/form";
    }

    @PostMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','ARCHIVIST')")
    public String update(@PathVariable UUID id, @Valid @ModelAttribute("document") DocumentDto dto, BindingResult result) {
        if (result.hasErrors()) {
            return "documents/form";
        }
        documentService.update(id, dto);
        return "redirect:/documents";
    }

    @PostMapping("/{id}/delete")
    @PreAuthorize("hasAnyRole('ADMIN','ARCHIVIST')")
    public String delete(@PathVariable UUID id) {
        documentService.delete(id);
        return "redirect:/documents";
    }
}
