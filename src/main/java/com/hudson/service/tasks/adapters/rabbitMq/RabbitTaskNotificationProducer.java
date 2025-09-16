package com.hudson.service.tasks.adapters.rabbitMq;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class RabbitTaskNotificationProducer {

    @Value("${producer.queues.task.notification}")
    private String queueName;

    @Value("${producer.routing.task.task-exchange}")
    private String exchangeName;

    private final Logger logger = LoggerFactory.getLogger(RabbitTaskNotificationProducer.class);
    private final RabbitTemplate rabbitTemplate;

    public RabbitTaskNotificationProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendMessage(String message){
        this.rabbitTemplate.convertAndSend(exchangeName, "task-routing-key", message);
        logger.info("Sending message to queue: {}", message);
    }
}
