package tn.mybiat.notify;

import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SmsNotificationListener {
    private final SmsService smsService;

    @RabbitListener(queues = "${notifications.queue.sms:notifications.sms}")
    public void onMessage(NotificationEvent event) {
        // canal SMS uniquement
        if (!"SMS".equalsIgnoreCase(event.channel())) return;
        smsService.send(event.to(), event.body());
    }
}
