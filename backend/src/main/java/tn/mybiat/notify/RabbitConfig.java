package tn.mybiat.notify;

import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.beans.factory.annotation.Value;

@Configuration
public class RabbitConfig {

    @Value("${notifications.exchange:notifications}")
    private String exchangeName;
    @Value("${notifications.queue.sms:notifications.sms}")
    private String smsQueueName;
    @Value("${notifications.queue.email:notifications.email}")
    private String emailQueueName;
    @Value("${notifications.queue.dlq:notifications.dlq}")
    private String dlqName;

    @Bean
    public TopicExchange notificationsExchange() {
        return ExchangeBuilder.topicExchange(exchangeName).durable(true).build();
    }

    @Bean
    public Queue smsQueue() {
        return QueueBuilder.durable(smsQueueName)
                .withArgument("x-dead-letter-exchange", exchangeName)
                .withArgument("x-dead-letter-routing-key", "dlq")
                .build();
    }

    @Bean
    public Queue emailQueue() {
        return QueueBuilder.durable(emailQueueName)
                .withArgument("x-dead-letter-exchange", exchangeName)
                .withArgument("x-dead-letter-routing-key", "dlq")
                .build();
    }

    @Bean
    public Queue dlq() {
        return QueueBuilder.durable(dlqName).build();
    }

    @Bean
    public Binding smsBinding(TopicExchange notificationsExchange, Queue smsQueue) {
        return BindingBuilder.bind(smsQueue).to(notificationsExchange).with("sms.#");
    }

    @Bean
    public Binding emailBinding(TopicExchange notificationsExchange, Queue emailQueue) {
        return BindingBuilder.bind(emailQueue).to(notificationsExchange).with("email.#");
    }

    @Bean
    public Binding dlqBinding(TopicExchange notificationsExchange, Queue dlq) {
        return BindingBuilder.bind(dlq).to(notificationsExchange).with("dlq");
    }

    @Bean
    public Jackson2JsonMessageConverter jackson2JsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }
}
