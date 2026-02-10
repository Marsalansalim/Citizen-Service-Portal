package com.csp.entity;

import jakarta.persistence.*;
import java.time.LocalDate;



@Entity                          // Marks this class as a JPA entity
@Table(name = "audit_report")    // Maps this entity to the "audit_report" table
public class AuditReport {

    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "report_id")
    private int reportId;


    @Column(name = "created_date")
    private LocalDate createdDate;


    @Column(name = "action", nullable = false, length = 255)
    private String action;

    public AuditReport() {
    }

    
    public AuditReport(int reportId, LocalDate createdDate, String action) {
        this.reportId = reportId;
        this.createdDate = createdDate;
        this.action = action;
    }

    
    public int getReportId() {
        return reportId;
    }

    
    public void setReportId(int reportId) {
        this.reportId = reportId;
    }

    
    public LocalDate getCreatedDate() {
        return createdDate;
    }

    
    public void setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
    }

    
    public String getAction() {
        return action;
    }

    
    public void setAction(String action) {
        this.action = action;
    }
}
