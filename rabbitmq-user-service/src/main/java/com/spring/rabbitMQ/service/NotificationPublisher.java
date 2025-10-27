package com.spring.rabbitMQ.service;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import com.spring.rabbitMQ.config.RabbitConfigProducer;
import com.spring.rabbitMQ.dto.NotificationMessage;

@Service
public class NotificationPublisher {
	
    private final RabbitTemplate rabbitTemplate;
    public static final String ROUTING_KEY = "notification.email";

    public NotificationPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void publishEmailNotification(NotificationMessage message) {
        rabbitTemplate.convertAndSend(RabbitConfigProducer.NOTIF_EXCHANGE, ROUTING_KEY, message);
    }
}
