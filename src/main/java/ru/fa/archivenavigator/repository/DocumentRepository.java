package ru.fa.archivenavigator.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import ru.fa.archivenavigator.entity.Document;

import java.util.UUID;
import java.util.List;

@Repository
public interface DocumentRepository extends JpaRepository<Document, UUID>, JpaSpecificationExecutor<Document> {

    interface SenderCountProjection {
        String getSender();
        Long getCount();
    }

    @Query("select d.sender as sender, count(d) as count from Document d group by d.sender order by count(d) desc")
    List<SenderCountProjection> countBySender();
}
