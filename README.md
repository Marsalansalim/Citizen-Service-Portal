# Citizen Service Portal – Spring Boot Project
Citizen Service Portal (CSP)

A role-based web application built using Spring Boot that digitizes government service requests and implements a structured workflow for application verification and approval.

Features

Role-based access (Citizen, Clerk, Officer, Admin)

Citizen application submission with document upload

Multi-stage verification and approval workflow

Application status tracking with history

PDF certificate generation and download

Secure authentication using Spring Security (BCrypt)

Tech Stack

Backend: Spring Boot, Spring MVC, Spring Security

Database: MySQL, Spring Data JPA (Hibernate)

Frontend: Thymeleaf, HTML, CSS

Architecture: Layered MVC (Controller → Service → Repository)

Workflow

Citizen submits application → Clerk verifies → Officer approves/rejects → Certificate generated.

Author: Mohammad Arsalan
