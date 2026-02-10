package com.csp.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.csp.entity.Notification;


public interface NotificationRepository extends JpaRepository<Notification, Integer> {

    
    List<Notification> findByApplicationApplicationId(int applicationId);
}
