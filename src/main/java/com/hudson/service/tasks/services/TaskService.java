package com.hudson.service.tasks.services;

import com.hudson.service.tasks.adapters.integrations.ServiceNotificationClient;
import com.hudson.service.tasks.adapters.dtos.NotificationRequest;
import com.hudson.service.tasks.adapters.rabbitMq.RabbitTaskNotificationProducer;
import com.hudson.service.tasks.dtos.TaskDTO;
import com.hudson.service.tasks.entities.Task;
import com.hudson.service.tasks.repository.TaskRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private ServiceNotificationClient serviceNotificationClient;

    @Autowired
    private RabbitTaskNotificationProducer rabbitTaskNotificationProducer;

    public Task createTask(TaskDTO taskDto){
        var task = new Task(taskDto);
        return taskRepository.save(task);
    }

    public List<Task> getTasks(){
        return taskRepository.findAll();
    }

    @Transactional
    public void sendNotification(){
        var tasks = this.taskRepository.findByDateCloseToExpiration(LocalDateTime.now().plusDays(1));
        for (Task task : tasks) {
            if (!task.isNotified()){
                rabbitTaskNotificationProducer.sendMessage(task.getId().toString());
                task.setNotified(true);
                taskRepository.saveAndFlush(task);
            }
        }
    }

    public Task findById(Long id){
        var task = this.taskRepository.findById(id);
        return task.orElse(null);
    }

    public void saveTask(Task task){
        this.taskRepository.save(task);
    }
}
