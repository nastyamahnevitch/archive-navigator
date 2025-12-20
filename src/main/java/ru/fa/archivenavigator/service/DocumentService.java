package ru.fa.archivenavigator.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.fa.archivenavigator.dto.DocumentDto;
import ru.fa.archivenavigator.dto.DocumentSenderStatDto;
import ru.fa.archivenavigator.entity.Document;
import ru.fa.archivenavigator.exception.NotFoundException;
import ru.fa.archivenavigator.mapper.DocumentMapper;
import ru.fa.archivenavigator.repository.DocumentRepository;

import java.util.UUID;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DocumentService {
    private final DocumentRepository documentRepository;

    public Page<Document> search(String query, Pageable pageable) {
        Specification<Document> spec = Specification.where(null);
        if (query != null && !query.isBlank()) {
            String like = "%" + query.toLowerCase() + "%";
            spec = spec.and((root, cq, cb) -> cb.or(
                    cb.like(cb.lower(root.get("sender")), like),
                    cb.like(cb.lower(root.get("docType")), like),
                    cb.like(cb.lower(root.get("subject")), like),
                    cb.like(cb.lower(root.get("outgoingNumber")), like)
            ));
        }
        return documentRepository.findAll(spec, pageable);
    }

    public Document get(UUID id) {
        return documentRepository.findById(id).orElseThrow(() -> new NotFoundException("Документ не найден"));
    }

    @Transactional
    public Document create(DocumentDto dto) {
        return documentRepository.save(DocumentMapper.toEntity(dto));
    }

    @Transactional
    public Document update(UUID id, DocumentDto dto) {
        Document existing = get(id);
        existing.setSender(dto.getSender());
        existing.setDocType(dto.getDocType());
        existing.setSubject(dto.getSubject());
        existing.setDocumentDate(dto.getDocumentDate());
        existing.setOutgoingNumber(dto.getOutgoingNumber());
        return documentRepository.save(existing);
    }

    @Transactional
    public void delete(UUID id) {
        documentRepository.deleteById(id);
    }

    public List<DocumentSenderStatDto> getSenderStats() {
        return documentRepository.countBySender().stream()
                .map(p -> new DocumentSenderStatDto(p.getSender() != null ? p.getSender() : "Не указан", p.getCount()))
                .collect(Collectors.toList());
    }
}
