package com.hms.appointment.Appointment.service;

import com.hms.appointment.Appointment.entity.Notification;
import java.util.List;

public interface NotificationService {
    void createNotification(Long userId, String message);
    List<Notification> getNotifications(Long userId);
    long getUnreadCount(Long userId);
    void markAsRead(Long id);
}
