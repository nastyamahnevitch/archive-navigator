package ru.fa.archivenavigator.mapper;

import ru.fa.archivenavigator.dto.DocumentCardDto;
import ru.fa.archivenavigator.entity.CaseFile;
import ru.fa.archivenavigator.entity.Document;
import ru.fa.archivenavigator.entity.DocumentCard;

public class DocumentCardMapper {
    private DocumentCardMapper() {}

    public static DocumentCard toEntity(DocumentCardDto dto, CaseFile caseFile) {
        Document document = DocumentMapper.toEntity(dto.getDocument());
        return DocumentCard.builder()
                .id(dto.getId())
                .incomingNumber(dto.getIncomingNumber())
                .registrationDate(dto.getRegistrationDate())
                .pagesCount(dto.getPagesCount())
                .status(dto.getStatus())
                .caseFile(caseFile)
                .document(document)
                .build();
    }

    public static DocumentCardDto toDto(DocumentCard entity) {
        DocumentCardDto dto = new DocumentCardDto();
        dto.setId(entity.getId());
        dto.setIncomingNumber(entity.getIncomingNumber());
        dto.setRegistrationDate(entity.getRegistrationDate());
        dto.setPagesCount(entity.getPagesCount());
        dto.setStatus(entity.getStatus());
        dto.setCaseFileId(entity.getCaseFile().getId());
        dto.setDocument(DocumentMapper.toDto(entity.getDocument()));
        return dto;
    }
}
