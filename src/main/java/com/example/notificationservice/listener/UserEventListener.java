package com.example.notificationservice.listener;

import com.example.notificationservice.config.KafkaConfig;
import com.example.notificationservice.dto.NotificationMessage;
import com.example.notificationservice.mail.MailService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class UserEventListener {
    private final MailService mailService;

    public UserEventListener(MailService mailService) {
        this.mailService = mailService;
    }

    @KafkaListener(topics = KafkaConfig.TOPIC, groupId = "notification-service-group")
    public void onMessage(NotificationMessage msg) {
        if (msg == null || msg.getEmail() == null || msg.getOperation() == null)
            return;

        String to = msg.getEmail();
        if (msg.getOperation() == NotificationMessage.Operation.CREATE) {
            mailService.sendSimpleEmail(to, "Аккаунт создан", "Здравствуйте! Ваш аккаунт на сайте ваш сайт был успешно создан.");
        } else if (msg.getOperation() == NotificationMessage.Operation.DELETE) {
            mailService.sendSimpleEmail(to, "Аккаунт удален", "Здравствуйте! Ваш аккаунт был удален. ");
        }
    }
}
