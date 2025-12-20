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
import ru.fa.archivenavigator.dto.CaseFileDto;
import ru.fa.archivenavigator.entity.CaseFile;
import ru.fa.archivenavigator.mapper.CaseFileMapper;
import ru.fa.archivenavigator.service.CaseFileService;

import java.util.UUID;

@Controller
@RequestMapping("/case-files")
@RequiredArgsConstructor
public class CaseFileController {

    private final CaseFileService caseFileService;

    @GetMapping
    public String list(@RequestParam(value = "q", required = false) String query,
                       @RequestParam(value = "page", defaultValue = "0") int page,
                       @RequestParam(value = "sort", defaultValue = "organization") String sort,
                       Model model) {
        Pageable pageable = PageRequest.of(page, 10, Sort.by(sort).ascending());
        Page<CaseFile> caseFiles = caseFileService.search(query, pageable);
        model.addAttribute("caseFiles", caseFiles);
        model.addAttribute("query", query);
        model.addAttribute("sort", sort);
        return "case-files/list";
    }

    @GetMapping("/create")
    @PreAuthorize("hasAnyRole('ADMIN','ARCHIVIST')")
    public String createForm(Model model) {
        model.addAttribute("caseFile", new CaseFileDto());
        return "case-files/form";
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','ARCHIVIST')")
    public String create(@Valid @ModelAttribute("caseFile") CaseFileDto dto, BindingResult result) {
        if (result.hasErrors()) {
            return "case-files/form";
        }
        CaseFile saved = caseFileService.create(dto);
        return "redirect:/case-files";
    }

    @GetMapping("/{id}")
    public String view(@PathVariable UUID id, Model model) {
        CaseFile caseFile = caseFileService.get(id);
        model.addAttribute("caseFile", caseFile);
        model.addAttribute("caseFileDto", CaseFileMapper.toDto(caseFile));
        return "case-files/view";
    }

    @GetMapping("/{id}/edit")
    @PreAuthorize("hasAnyRole('ADMIN','ARCHIVIST')")
    public String editForm(@PathVariable UUID id, Model model) {
        CaseFile caseFile = caseFileService.get(id);
        model.addAttribute("caseFile", CaseFileMapper.toDto(caseFile));
        return "case-files/form";
    }

    @PostMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','ARCHIVIST')")
    public String update(@PathVariable UUID id,
                         @Valid @ModelAttribute("caseFile") CaseFileDto dto,
                         BindingResult result) {
        if (result.hasErrors()) {
            return "case-files/form";
        }
        caseFileService.update(id, dto);
        return "redirect:/case-files";
    }

    @PostMapping("/{id}/delete")
    @PreAuthorize("hasAnyRole('ADMIN','ARCHIVIST')")
    public String delete(@PathVariable UUID id, Model model) {
        caseFileService.delete(id);
        return "redirect:/case-files";
    }
}
