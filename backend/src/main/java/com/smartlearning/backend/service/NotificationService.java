package com.smartlearning.backend.service;

import com.smartlearning.backend.dto.NotificationResponse;
import com.smartlearning.backend.entity.Notification;
import org.springframework.data.domain.Page;
import java.util.List;

public interface NotificationService {

    Notification createNotification(Notification notification);

    Page<NotificationResponse> getNotifications(
        Long userId,
        int page,
        int size,
        String sortBy,
        String sortDir);

    NotificationResponse markAsRead(Long notificationId);

    void deleteNotification(Long notificationId);

    long getUnreadCount(Long userId);
}