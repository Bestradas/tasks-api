package dev.bryan.tasks_api.task;

import java.util.Objects;

public record TaskSummary(
        Long id,
        String title,
        TaskStatus status) {
    public TaskSummary {
        Objects.requireNonNull(title, "title must not be null");
        if (title.isBlank()) {
            throw new IllegalArgumentException("title must not be blank");
        }
        Objects.requireNonNull(status, "status must not be null");
    }

    static TaskSummary from(Task task) {
        return new TaskSummary(task.getId(), task.getTitle(), task.getStatus());
    }
}
