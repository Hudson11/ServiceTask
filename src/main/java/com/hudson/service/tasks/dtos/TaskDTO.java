package com.hudson.service.tasks.dtos;

import java.time.LocalDateTime;

public record TaskDTO(String title, String email, LocalDateTime dueDate, boolean notified) {
}
