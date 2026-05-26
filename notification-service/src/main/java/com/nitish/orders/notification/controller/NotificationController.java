package com.nitish.orders.notification.controller;

import com.nitish.orders.notification.dto.NotificationRequest;
import com.nitish.orders.notification.entity.Notification;
import com.nitish.orders.notification.service.NotificationService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @PostMapping
    public Notification sendNotification(@Valid @RequestBody NotificationRequest request) {
        return notificationService.sendNotification(request);
    }

    @GetMapping("/{recipient}")
    public List<Notification> getNotificationsByRecipient(@PathVariable String recipient) {
        return notificationService.getNotificationsByRecipient(recipient);
    }
}
