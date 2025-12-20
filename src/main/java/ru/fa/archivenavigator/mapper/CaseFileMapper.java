package ru.fa.archivenavigator.mapper;

import ru.fa.archivenavigator.dto.CaseFileDto;
import ru.fa.archivenavigator.entity.CaseFile;

public class CaseFileMapper {
    private CaseFileMapper() {}

    public static CaseFile toEntity(CaseFileDto dto) {
        return CaseFile.builder()
                .id(dto.getId())
                .organization(dto.getOrganization())
                .title(dto.getTitle())
                .caseNumber(dto.getCaseNumber())
                .startDate(dto.getStartDate())
                .endDate(dto.getEndDate())
                .storageLocation(dto.getStorageLocation())
                .build();
    }

    public static CaseFileDto toDto(CaseFile entity) {
        CaseFileDto dto = new CaseFileDto();
        dto.setId(entity.getId());
        dto.setOrganization(entity.getOrganization());
        dto.setTitle(entity.getTitle());
        dto.setCaseNumber(entity.getCaseNumber());
        dto.setStartDate(entity.getStartDate());
        dto.setEndDate(entity.getEndDate());
        dto.setStorageLocation(entity.getStorageLocation());
        return dto;
    }
}
