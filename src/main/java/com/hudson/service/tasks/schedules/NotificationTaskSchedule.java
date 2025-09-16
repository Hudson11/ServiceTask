package com.hudson.service.tasks.schedules;

import com.hudson.service.tasks.services.TaskService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class NotificationTaskSchedule {

    private final TaskService taskService;

    public NotificationTaskSchedule(TaskService taskService){
        this.taskService = taskService;
    }

    @Scheduled(fixedRate = 1000)
    public void sendNotification(){
        this.taskService.sendNotification();
    }
}
