package com.smartlearning.backend.controller;

import com.smartlearning.backend.dto.NotificationResponse;
import com.smartlearning.backend.entity.Notification;
import com.smartlearning.backend.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    @PostMapping
    public Notification createNotification(
            @RequestBody Notification notification) {

        return notificationService.createNotification(notification);
    }

   @GetMapping("/user/{userId}")
    public Page<NotificationResponse> getNotifications(

            @PathVariable Long userId,

            @RequestParam(defaultValue = "0") int page,

            @RequestParam(defaultValue = "10") int size,

            @RequestParam(defaultValue = "createdAt") String sortBy,

            @RequestParam(defaultValue = "desc") String sortDir) {

        return notificationService.getNotifications(
                userId,
                page,
                size,
                sortBy,
                sortDir);
    }

    @PutMapping("/{id}/read")
    public NotificationResponse markAsRead(
            @PathVariable Long id) {

        return notificationService.markAsRead(id);
    }

    @DeleteMapping("/{id}")
    public String deleteNotification(
            @PathVariable Long id) {

        notificationService.deleteNotification(id);
        return "Notification deleted successfully.";
    }

    @GetMapping("/user/{userId}/count")
    public long unreadCount(
            @PathVariable Long userId) {

        return notificationService.getUnreadCount(userId);
    }
}