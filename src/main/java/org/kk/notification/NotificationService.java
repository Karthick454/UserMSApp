package org.kk.notification;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.kk.notification.model.UserCreatedEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class NotificationService {
    private final JavaMailSender mailSender;

    @KafkaListener(topics = "user-created-events", groupId = "${spring.kafka.consumer.group-id}")
    public void onUserCreated(UserCreatedEvent event) {
        log.info("Consumed UserCreatedEvent for id={}, sending onboarding email...", event.id());

        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("noreply@demoapp.com");
        message.setTo(event.email());
        message.setSubject("Welcome aboard, " + event.fullName() + "!");
        message.setText("Hi " + event.fullName() + ",\n\nYour account has been successfully created and you are now onboarded.");

        mailSender.send(message);
        log.info("Onboarding email sent to {}", event.email());
    }
}
