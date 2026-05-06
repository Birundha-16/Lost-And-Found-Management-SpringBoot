package com.lostandfound.service;

import com.lostandfound.model.Notification;
import com.lostandfound.repository.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class NotificationService {

    @Autowired
    private NotificationRepository notificationRepository;

    private static final AtomicInteger notifCounter = new AtomicInteger(1);

    public NotificationService(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
        notifCounter.set((int) notificationRepository.count() + 1);
    }

    public Notification addNotification(String userId, String message, String type) {
        Notification notif = new Notification(userId, message, type);
        notif.setNotificationId("NOT" + String.format("%03d", notifCounter.getAndIncrement()));
        return notificationRepository.save(notif);
    }

    public List<Notification> getUserNotifications(String userId) {
        return notificationRepository.findByUserId(userId);
    }

    public List<Notification> getUnreadNotifications(String userId) {
        return notificationRepository.findByUserIdAndRead(userId, false);
    }

    public void markAllRead(String userId) {
        List<Notification> unread = notificationRepository.findByUserIdAndRead(userId, false);
        unread.forEach(n -> n.setRead(true));
        notificationRepository.saveAll(unread);
    }
}
