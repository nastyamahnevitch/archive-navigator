package ru.fa.archivenavigator.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.GenericGenerator;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "document_cards", uniqueConstraints = {
        @UniqueConstraint(name = "uk_document_cards_incoming", columnNames = "incoming_number"),
        @UniqueConstraint(name = "uk_document_cards_document", columnNames = "document_id")
})
public class DocumentCard {
    @Id
    @GeneratedValue(generator = "uuid2")
    @GenericGenerator(name = "uuid2", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(columnDefinition = "uuid")
    private UUID id;

    @Column(name = "incoming_number", nullable = false)
    private String incomingNumber;

    @Column(nullable = false)
    private LocalDate registrationDate;

    private Integer pagesCount;

    @Column(nullable = false)
    private String status;

    @ManyToOne(optional = false)
    @JoinColumn(name = "case_file_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_document_cards_case"))
    private CaseFile caseFile;

    @OneToOne(optional = false, cascade = CascadeType.ALL)
    @JoinColumn(name = "document_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_document_cards_document"))
    private Document document;
}
