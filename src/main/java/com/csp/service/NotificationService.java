package com.csp.service;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.csp.entity.Application;
import com.csp.entity.Notification;
import com.csp.repository.NotificationRepository;


@Service
public class NotificationService {

    @Autowired
    private NotificationRepository notificationRepository;

    
    public void sendNotification(Application application, String message) {

        Notification notification = new Notification();
        notification.setApplication(application);
        notification.setMessage(message);
        notification.setSentDate(LocalDate.now());

        notificationRepository.save(notification);
    }
}
