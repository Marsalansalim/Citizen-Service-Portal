package com.csp.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.csp.entity.Clerk;


public interface ClerkRepository extends JpaRepository<Clerk, Integer> {
	
	Optional<Clerk> findByEmail(String email);
	
}
