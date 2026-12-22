package dev.bryan.tasks_api.task;

import java.time.Instant;
import java.time.LocalDate;

record TaskResponse(Long id, String title, String description, TaskStatus status,
        LocalDate dueDate, Instant createdAt, Instant updatedAt) {

    static TaskResponse from(Task task) {
        return new TaskResponse(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus(),
                task.getDueDate(),
                task.getCreatedAt(),
                task.getUpdatedAt());
    }
}
