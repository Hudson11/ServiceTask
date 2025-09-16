package com.hudson.service.tasks.entities;

import com.hudson.service.tasks.dtos.TaskDTO;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String email;
    private LocalDateTime dueDate;
    private boolean notified;

    public Task(TaskDTO taskDto) {
        this.title = taskDto.title();
        this.email = taskDto.email();
        this.dueDate = taskDto.dueDate();
        this.notified = taskDto.notified();
    }
}
