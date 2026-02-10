package com.csp.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.csp.entity.Citizen;


public interface CitizenRepository extends JpaRepository<Citizen, Integer> {

    
    Optional<Citizen> findByEmail(String email);
}
