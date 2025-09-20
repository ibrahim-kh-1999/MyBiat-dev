package tn.mybiat.notify;

import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class EmailNotificationListener {
    private final EmailService emailService;

    @RabbitListener(queues = "${notifications.queue.email:notifications.email}")
    public void onMessage(NotificationEvent event) throws Exception {
        if (!"EMAIL".equalsIgnoreCase(event.channel())) return;
        String subject = (event.subject() != null && !event.subject().isBlank()) ? event.subject() : "Notification MyBiat";
        emailService.send(event.to(), subject, event.body());
    }
}
