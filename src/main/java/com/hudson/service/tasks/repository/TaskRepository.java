package com.hudson.service.tasks.repository;

import com.hudson.service.tasks.entities.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    @Query("select task from Task task where task.dueDate <= :date and task.notified is false")
    public List<Task> findByDateCloseToExpiration(LocalDateTime date);
}
