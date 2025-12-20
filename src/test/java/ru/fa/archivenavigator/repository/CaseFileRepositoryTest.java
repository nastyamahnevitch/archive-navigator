package ru.fa.archivenavigator.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import ru.archivenavigator.entity.CaseFile;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@org.springframework.test.context.ActiveProfiles("test")
class CaseFileRepositoryTest {
    @Autowired
    private CaseFileRepository caseFileRepository;

    @Test
    void searchByOrganization() {
        CaseFile cf = CaseFile.builder().organization("Тестовая организация").title("Дело 1").caseNumber("T-1").build();
        caseFileRepository.save(cf);

        Specification<CaseFile> spec = (root, cq, cb) -> cb.like(cb.lower(root.get("organization")), "%тестовая%" );
        List<CaseFile> results = caseFileRepository.findAll(spec, Pageable.unpaged()).getContent();
        assertThat(results).extracting(CaseFile::getOrganization).anyMatch(s -> s.contains("Тестовая"));
    }
}
