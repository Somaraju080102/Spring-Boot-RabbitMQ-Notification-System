package com.spring.rabbitMQ.listener;


import java.io.IOException;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.support.AmqpHeaders;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;

import com.rabbitmq.client.Channel;
import com.spring.rabbitMQ.config.RabbitConfigConsumer;
import com.spring.rabbitMQ.model.NotificationMessage;


@Component
public class NotificationListener {

    private final JavaMailSender mailSender;

    public NotificationListener(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @RabbitListener(queues = RabbitConfigConsumer.QUEUE)
    public void listen(NotificationMessage message, Channel channel , @Header(AmqpHeaders.DELIVERY_TAG) long tag) {
        try {
            // process: send email
            sendEmail(message);
            // ack
            channel.basicAck(tag, false);
        } catch (Exception ex) {
            // log
            try {
                // negative acknowledge and reject -> can be requeued or dead-lettered
                boolean requeue = false; // change to true if you want requeue
                channel.basicNack(tag, false, requeue);
            } catch (IOException e) {
                // log
            }
        }
    }

    private void sendEmail(NotificationMessage msg) {
        SimpleMailMessage mail = new SimpleMailMessage();
        mail.setTo(msg.getTo());
        mail.setSubject(msg.getSubject());
        mail.setText(msg.getBody());
        mailSender.send(mail);
    }
}
