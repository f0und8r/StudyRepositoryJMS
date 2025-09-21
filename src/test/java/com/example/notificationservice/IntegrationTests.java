package com.example.notificationservice;

import com.example.notificationservice.dto.NotificationMessage;
import com.example.notificationservice.mail.MailService;
import com.icegreen.greenmail.junit5.GreenMailExtension;
import com.icegreen.greenmail.util.ServerSetupTest;
import jakarta.mail.internet.MimeMessage;
import org.junit.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("test")
public class IntegrationTests {

    @Autowired
    private MailService mailService;

    @RegisterExtension
    static GreenMailExtension greenMail = new GreenMailExtension(ServerSetupTest.SMTP);

    @Test
    public void testSendCreateEmail() throws Exception {
        NotificationMessage msg = new NotificationMessage(NotificationMessage.Operation.
                CREATE, "test@example.com");
        mailService.sendSimpleEmail(msg.getEmail(), "Аккаунт создан",
                "Здравствуйте! Ваш аккаунт на сайте ваш сайт был успешно создан.");

        MimeMessage[] received = greenMail.getReceivedMessages();
        assertThat(received).hasSize(1);
        assertThat(received[0].getSubject()).isEqualTo("Аккаунт создан");
        assertThat(received[0].getAllRecipients()).isEqualTo("test@example.com");
    }

    @Test
    public void testSendDeleteEmail() throws Exception {
        NotificationMessage msg = new NotificationMessage(NotificationMessage.Operation.DELETE, "test@example.com");
        mailService.sendSimpleEmail(msg.getEmail(), "Аккаунт удален",
                "Здравствуйте! Ваш аккаунт был удалён.");

        MimeMessage[] received = greenMail.getReceivedMessages();
        assertThat(received).hasSize(1);
        assertThat(received[0].getSubject()).isEqualTo("Аккаунт удален");
        assertThat(received[0].getAllRecipients()[0].toString()).isEqualTo("test@example.com");
    }

}
