package com.hudson.service.tasks.adapters.rabbitMq;

import com.hudson.service.tasks.adapters.dtos.NotificationRequest;
import com.hudson.service.tasks.adapters.integrations.ServiceNotificationClient;
import com.hudson.service.tasks.services.TaskService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class RabbitTaskConsumer {

    private final Logger logger = LoggerFactory.getLogger(RabbitTaskConsumer.class);
    private final ServiceNotificationClient serviceNotificationClient;
    private final TaskService taskService;

    public  RabbitTaskConsumer(ServiceNotificationClient serviceNotificationClient, TaskService taskService) {
        this.serviceNotificationClient = serviceNotificationClient;
        this.taskService = taskService;
    }

    @RabbitListener(queues = "task-notification")
    public void receiveMessage(String message) {
        logger.info("Received message: {}.", message);
        var task = this.taskService.findById(Long.parseLong(message));
        this.serviceNotificationClient.sendNotification(new NotificationRequest(task.getTitle(), task.getEmail()));
    }
}
