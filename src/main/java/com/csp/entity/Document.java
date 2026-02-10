package com.csp.entity;

import jakarta.persistence.*;


@Entity
@Table(name = "document")
public class Document {

    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "document_id")
    private int documentId;

    
    @Column(name = "document_name", nullable = false)
    private String documentName;

    
    @Column(name = "document_type", nullable = false)
    private String documentType;

    
    @Column(name = "file_path", nullable = false)
    private String filePath;

    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "application_id", nullable = false)
    private Application application;

    
    public Document() {
    }

   
    public Document(int documentId,
                    String documentName,
                    String documentType,
                    String filePath,
                    Application application) {

        this.documentId = documentId;
        this.documentName = documentName;
        this.documentType = documentType;
        this.filePath = filePath;
        this.application = application;
    }

    // -------------------- Getters & Setters --------------------

    public int getDocumentId() {
        return documentId;
    }

    public void setDocumentId(int documentId) {
        this.documentId = documentId;
    }

    public String getDocumentName() {
        return documentName;
    }

    public void setDocumentName(String documentName) {
        this.documentName = documentName;
    }

    public String getDocumentType() {
        return documentType;
    }

    public void setDocumentType(String documentType) {
        this.documentType = documentType;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public Application getApplication() {
        return application;
    }

    public void setApplication(Application application) {
        this.application = application;
    }
}
