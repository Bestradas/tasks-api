package dev.bryan.tasks_api.task;

import java.time.LocalDate;

record CreateTaskRequest(String title, String description, LocalDate dueDate) {
}