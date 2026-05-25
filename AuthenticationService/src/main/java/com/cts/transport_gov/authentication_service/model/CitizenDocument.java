package com.cts.transport_gov.authentication_service.model;

import java.time.LocalDate;

import com.cts.transport_gov.authentication_service.enums.DocumentVerificationStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "citizen_documents")
public class CitizenDocument {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "document_id", updatable = false, nullable = false)
    private Long documentId;

    //  Must have citizen
    @NotNull(message = "Citizen is required")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "citizen_id", nullable = false)
    private Citizen citizen;

    //  Not empty
    @NotBlank(message = "Document type is required")
    private String docType;

    //  Not empty
    @NotBlank(message = "File path is required")
    private String fileURI;

    //  Cannot be null
    @NotNull(message = "Upload date is required")
    private LocalDate uploadedDate;

    //  Must have status
    @NotNull(message = "Verification status is required")
    @Enumerated(EnumType.STRING)
    private DocumentVerificationStatus verificationStatus;
}