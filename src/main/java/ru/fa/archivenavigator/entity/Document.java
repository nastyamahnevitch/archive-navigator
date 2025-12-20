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
@Table(name = "documents")
public class Document {
    @Id
    @GeneratedValue(generator = "uuid2")
    @GenericGenerator(name = "uuid2", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(columnDefinition = "uuid")
    private UUID id;

    @Column(nullable = false)
    private String sender;

    @Column(nullable = false)
    private String docType;

    @Column(nullable = false)
    private String subject;

    private LocalDate documentDate;

    private String outgoingNumber;

    @OneToOne(mappedBy = "document")
    private DocumentCard documentCard;
}
