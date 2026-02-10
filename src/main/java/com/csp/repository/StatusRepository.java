package com.csp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.csp.entity.Status;


public interface StatusRepository extends JpaRepository<Status, Integer> {

    
    Status findByStatusName(String statusName);
}
