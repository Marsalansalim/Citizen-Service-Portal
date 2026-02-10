package com.csp.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.csp.entity.Officer;


public interface OfficerRepository extends JpaRepository<Officer, Integer> {
	
	Optional<Officer> findByEmail(String email);
}
