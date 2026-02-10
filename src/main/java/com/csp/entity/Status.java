package com.csp.entity;

import jakarta.persistence.*;


@Entity
@Table(name = "status")
public class Status {

    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "status_id")
    private int statusId;

    
    @Column(name = "status_name", nullable = false, unique = true, length = 50)
    private String statusName;

    
    @Column(name = "description", length = 255)
    private String description;

    // Default constructor required by JPA
    public Status() {
    }

    // Parameterized constructor
    public Status(int statusId, String statusName, String description) {
        this.statusId = statusId;
        this.statusName = statusName;
        this.description = description;
    }

    // Getters and Setters
    public int getStatusId() {
        return statusId;
    }

    public void setStatusId(int statusId) {
        this.statusId = statusId;
    }

    public String getStatusName() {
        return statusName;
    }

    public void setStatusName(String statusName) {
        this.statusName = statusName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
