package com.spring.rabbitMQ.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.rabbitMQ.dto.NotificationMessage;
import com.spring.rabbitMQ.service.NotificationPublisher;

@RestController
@RequestMapping("/api/v1/notify")
public class NotifyController {
    private final NotificationPublisher publisher;

    public NotifyController(NotificationPublisher publisher) {
        this.publisher = publisher;
    }

    @PostMapping("/email")
    public ResponseEntity<?> notifyEmail(@RequestBody NotificationMessage msg) {
        publisher.publishEmailNotification(msg);
        return ResponseEntity.accepted().build();
    }
}

