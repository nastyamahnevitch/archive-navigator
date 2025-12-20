package ru.fa.archivenavigator.mapper;

import ru.fa.archivenavigator.dto.DocumentDto;
import ru.fa.archivenavigator.entity.Document;

public class DocumentMapper {
    private DocumentMapper() {}

    public static Document toEntity(DocumentDto dto) {
        return Document.builder()
                .id(dto.getId())
                .sender(dto.getSender())
                .docType(dto.getDocType())
                .subject(dto.getSubject())
                .documentDate(dto.getDocumentDate())
                .outgoingNumber(dto.getOutgoingNumber())
                .build();
    }

    public static DocumentDto toDto(Document entity) {
        DocumentDto dto = new DocumentDto();
        dto.setId(entity.getId());
        dto.setSender(entity.getSender());
        dto.setDocType(entity.getDocType());
        dto.setSubject(entity.getSubject());
        dto.setDocumentDate(entity.getDocumentDate());
        dto.setOutgoingNumber(entity.getOutgoingNumber());
        return dto;
    }
}
