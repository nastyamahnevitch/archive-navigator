package ru.fa.archivenavigator.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import ru.fa.archivenavigator.entity.CaseFile;

import java.util.UUID;

@Repository
public interface CaseFileRepository extends JpaRepository<CaseFile, UUID>, JpaSpecificationExecutor<CaseFile> {
    boolean existsByOrganizationAndCaseNumber(String organization, String caseNumber);
}
