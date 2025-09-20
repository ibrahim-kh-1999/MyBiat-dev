package tn.mybiat.notify;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {
  @Value("${sendgrid.apiKey}") private String apiKey;
  @Value("${sendgrid.from}") private String from;
  private final RabbitTemplate rabbit;

  public static final String QUEUE_EMAIL = "notifications.email";
  public static final String QUEUE_SMS = "notifications.sms";

  public NotificationService(RabbitTemplate rabbit) { this.rabbit = rabbit; }

  public void sendEmail(String to, String subject, String body) {
    rabbit.convertAndSend(QUEUE_EMAIL, to + "|" + subject + "|" + body);
  }

  public void sendSms(String to, String body) {
    rabbit.convertAndSend(QUEUE_SMS, to + "|" + body);
  }
}
