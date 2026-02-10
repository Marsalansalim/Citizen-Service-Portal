package com.csp.service;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.csp.entity.AuditReport;
import com.csp.repository.AuditReportRepository;


@Service
public class AuditService {

    @Autowired
    private AuditReportRepository auditReportRepository;

    
    public void logAction(String action) {

        AuditReport report = new AuditReport();
        report.setAction(action);
        report.setCreatedDate(LocalDate.now());

        auditReportRepository.save(report);
    }
}
