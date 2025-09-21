package com.example.notificationservice.web;

import com.example.notificationservice.dto.NotificationMessage;
import com.example.notificationservice.mail.MailService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/notify")
public class NotificationController {
    private final MailService mailService;

    public NotificationController(MailService mailService) {
        this.mailService = mailService;
    }

    @PostMapping
    public ResponseEntity<String> notifyNow(@RequestBody NotificationMessage message) {
        if (message == null || message.getEmail() == null || message.getOperation() == null) {
            return ResponseEntity.badRequest().body("operation and email are required");
        }

        String to = message.getEmail();
        if (message.getOperation() == NotificationMessage.Operation.CREATE) {
            mailService.sendSimpleEmail(to, "Аккаунт создан",
                    "Здравствуйте! Ваш аккаунт на сайте ваш сайт был успешно создан.");
        }else {
            mailService.sendSimpleEmail(to,"Аккаунт удалён", "Здравствуйте! Ваш аккаунт был удалён.");
        }

        return ResponseEntity.ok("email sent");
    }
}
