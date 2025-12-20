package ru.fa.archivenavigator.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.fa.archivenavigator.dto.CaseFileDto;
import ru.fa.archivenavigator.entity.CaseFile;
import ru.fa.archivenavigator.exception.NotFoundException;
import ru.fa.archivenavigator.exception.OperationNotAllowedException;
import ru.fa.archivenavigator.mapper.CaseFileMapper;
import ru.fa.archivenavigator.repository.CaseFileRepository;
import ru.fa.archivenavigator.repository.DocumentCardRepository;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class CaseFileService {
    private final CaseFileRepository caseFileRepository;
    private final DocumentCardRepository documentCardRepository;

    public Page<CaseFile> search(String query, Pageable pageable) {
        Specification<CaseFile> spec = Specification.where(null);
        if (query != null && !query.isBlank()) {
            String like = "%" + query.toLowerCase() + "%";
            spec = spec.and((root, cq, cb) -> cb.or(
                    cb.like(cb.lower(root.get("organization")), like),
                    cb.like(cb.lower(root.get("title")), like),
                    cb.like(cb.lower(root.get("caseNumber")), like)
            ));
        }
        return caseFileRepository.findAll(spec, pageable);
    }

    public CaseFile get(UUID id) {
        return caseFileRepository.findById(id).orElseThrow(() -> new NotFoundException("Дело не найдено"));
    }

    @Transactional
    public CaseFile create(CaseFileDto dto) {
        log.info("Создание дела {}-{}", dto.getOrganization(), dto.getCaseNumber());
        CaseFile caseFile = CaseFileMapper.toEntity(dto);
        return caseFileRepository.save(caseFile);
    }

    @Transactional
    public CaseFile update(UUID id, CaseFileDto dto) {
        CaseFile existing = get(id);
        existing.setOrganization(dto.getOrganization());
        existing.setTitle(dto.getTitle());
        existing.setCaseNumber(dto.getCaseNumber());
        existing.setStartDate(dto.getStartDate());
        existing.setEndDate(dto.getEndDate());
        existing.setStorageLocation(dto.getStorageLocation());
        return caseFileRepository.save(existing);
    }

    @Transactional
    public void delete(UUID id) {
        if (documentCardRepository.existsByCaseFileId(id)) {
            throw new OperationNotAllowedException("Нельзя удалить дело, пока в нем есть карточки");
        }
        caseFileRepository.deleteById(id);
    }
}
