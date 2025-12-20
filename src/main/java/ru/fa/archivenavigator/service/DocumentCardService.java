package ru.fa.archivenavigator.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.fa.archivenavigator.dto.DocumentCardDto;
import ru.fa.archivenavigator.entity.CaseFile;
import ru.fa.archivenavigator.entity.DocumentCard;
import ru.fa.archivenavigator.exception.NotFoundException;
import ru.fa.archivenavigator.mapper.DocumentCardMapper;
import ru.fa.archivenavigator.repository.CaseFileRepository;
import ru.fa.archivenavigator.repository.DocumentCardRepository;

import java.time.LocalDate;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DocumentCardService {
    private final DocumentCardRepository documentCardRepository;
    private final CaseFileRepository caseFileRepository;

    public Page<DocumentCard> search(String incoming, String status, LocalDate from, LocalDate to, Pageable pageable) {
        Specification<DocumentCard> spec = Specification.where(null);
        if (incoming != null && !incoming.isBlank()) {
            String like = "%" + incoming.toLowerCase() + "%";
            spec = spec.and((root, cq, cb) -> cb.like(cb.lower(root.get("incomingNumber")), like));
        }
        if (status != null && !status.isBlank()) {
            String like = "%" + status.toLowerCase() + "%";
            spec = spec.and((root, cq, cb) -> cb.like(cb.lower(root.get("status")), like));
        }
        if (from != null) {
            spec = spec.and((root, cq, cb) -> cb.greaterThanOrEqualTo(root.get("registrationDate"), from));
        }
        if (to != null) {
            spec = spec.and((root, cq, cb) -> cb.lessThanOrEqualTo(root.get("registrationDate"), to));
        }
        return documentCardRepository.findAll(spec, pageable);
    }

    public DocumentCard get(UUID id) {
        return documentCardRepository.findById(id).orElseThrow(() -> new NotFoundException("Карточка не найдена"));
    }

    @Transactional
    public DocumentCard create(DocumentCardDto dto) {
        CaseFile caseFile = caseFileRepository.findById(dto.getCaseFileId())
                .orElseThrow(() -> new NotFoundException("Дело не найдено"));
        DocumentCard card = DocumentCardMapper.toEntity(dto, caseFile);
        return documentCardRepository.save(card);
    }

    @Transactional
    public DocumentCard update(UUID id, DocumentCardDto dto) {
        DocumentCard existing = get(id);
        CaseFile caseFile = caseFileRepository.findById(dto.getCaseFileId())
                .orElseThrow(() -> new NotFoundException("Дело не найдено"));
        existing.setIncomingNumber(dto.getIncomingNumber());
        existing.setRegistrationDate(dto.getRegistrationDate());
        existing.setPagesCount(dto.getPagesCount());
        existing.setStatus(dto.getStatus());
        existing.setCaseFile(caseFile);
        existing.getDocument().setSender(dto.getDocument().getSender());
        existing.getDocument().setDocType(dto.getDocument().getDocType());
        existing.getDocument().setSubject(dto.getDocument().getSubject());
        existing.getDocument().setDocumentDate(dto.getDocument().getDocumentDate());
        existing.getDocument().setOutgoingNumber(dto.getDocument().getOutgoingNumber());
        return documentCardRepository.save(existing);
    }

    @Transactional
    public void delete(UUID id) {
        documentCardRepository.deleteById(id);
    }
}
