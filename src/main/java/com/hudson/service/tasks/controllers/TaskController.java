package com.hudson.service.tasks.controllers;

import com.hudson.service.tasks.dtos.TaskDTO;
import com.hudson.service.tasks.entities.Task;
import com.hudson.service.tasks.services.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/task")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @PostMapping()
    public ResponseEntity<Task> createTask(@RequestBody TaskDTO task){
        return ResponseEntity.ok(this.taskService.createTask(task));
    }

    @GetMapping()
    public ResponseEntity<List<Task>> getTask(){
        return ResponseEntity.ok(this.taskService.getTasks());
    }
}
