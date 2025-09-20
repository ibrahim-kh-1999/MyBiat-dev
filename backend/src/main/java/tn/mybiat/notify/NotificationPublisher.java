package tn.mybiat.notify;

import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class NotificationPublisher {
    private final RabbitTemplate rabbitTemplate;

    @Value("${notifications.exchange:notifications}")
    private String exchange;

    public void publish(NotificationEvent event) {
        String routingKey = switch (event.channel().toUpperCase()) {
            case "SMS" -> "sms." + event.type().toLowerCase();    // sms.otp , sms.application_validated...
            case "EMAIL" -> "email." + event.type().toLowerCase(); // email.otp , email.claim_received...
            default -> "email.general";
        };
        rabbitTemplate.convertAndSend(exchange, routingKey, event);
    }
}
