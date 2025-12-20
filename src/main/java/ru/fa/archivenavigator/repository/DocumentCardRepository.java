package ru.fa.archivenavigator.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import ru.fa.archivenavigator.entity.DocumentCard;

import java.util.UUID;

@Repository
public interface DocumentCardRepository extends JpaRepository<DocumentCard, UUID>, JpaSpecificationExecutor<DocumentCard> {
    boolean existsByIncomingNumber(String incomingNumber);
    boolean existsByCaseFileId(UUID caseFileId);
}
