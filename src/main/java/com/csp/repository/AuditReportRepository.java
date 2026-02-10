package com.csp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.csp.entity.AuditReport;

public interface AuditReportRepository extends JpaRepository<AuditReport, Integer> {
}
