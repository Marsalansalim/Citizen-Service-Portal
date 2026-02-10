package com.csp.entity;

import jakarta.persistence.*;
import java.time.LocalDate;


@Entity                         // Marks this class as a JPA entity
@Table(name = "notification")   // Maps this entity to the "notification" table
public class Notification {

   
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "notification_id")
    private int notificationId;


    @Column(name = "message", nullable = false, length = 255)
    private String message;


    @Column(name = "sent_date")
    private LocalDate sentDate;

    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "application_id")
    private Application application;

    /**
     * Default constructor required by JPA.
     */
    public Notification() {
    }

    
    public Notification(int notificationId, String message, LocalDate sentDate, Application application) {
        this.notificationId = notificationId;
        this.message = message;
        this.sentDate = sentDate;
        this.application = application;
    }

    
    public int getNotificationId() {
        return notificationId;
    }

    
    public void setNotificationId(int notificationId) {
        this.notificationId = notificationId;
    }

    
    public String getMessage() {
        return message;
    }

    
    public void setMessage(String message) {
        this.message = message;
    }

    
    public LocalDate getSentDate() {
        return sentDate;
    }

   
    public void setSentDate(LocalDate sentDate) {
        this.sentDate = sentDate;
    }

    
    public Application getApplication() {
        return application;
    }

    public void setApplication(Application application) {
        this.application = application;
    }
}
