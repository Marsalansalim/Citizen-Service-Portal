package com.csp.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.csp.entity.Document;


public interface DocumentService {

    
    void uploadDocument(int applicationId, String documentType, MultipartFile file);
    

    List<Document> getDocumentsByApplicationId(int applicationId);
}
