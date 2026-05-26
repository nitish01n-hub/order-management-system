package com.nitish.orders.notification.service;

import com.nitish.orders.notification.dto.NotificationRequest;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaNotificationConsumer {

    private final NotificationService notificationService;

    public KafkaNotificationConsumer(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @KafkaListener(topics = "order-events", groupId = "notification-service-group")
    public void consumeOrderEvent(String message) {
        NotificationRequest request = new NotificationRequest();
        request.setRecipient("customer@example.com");
        request.setSubject("Order Update");
        request.setMessage(message);

        notificationService.sendNotification(request);
    }
}
