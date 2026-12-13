package dev.bryan.tasks_api.task;

public enum TaskStatus {
    TODO,
    IN_PROGRESS,
    DONE;

    public TaskStatus next() {
        return switch (this) {
            case TODO -> IN_PROGRESS;
            case IN_PROGRESS, DONE -> DONE;
        };
    }
}
