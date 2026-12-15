package dev.bryan.tasks_api.task;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

public class TaskTest {
    @Test
    void newTaskStartsAsTodo() {
        var task = new Task("Write report", null, null);

        assertThat(task.getStatus()).isEqualTo(TaskStatus.TODO);
    }

    @Test
    void advanceMovesThroughTheWorkflowAndStopsAtDone() {
        var task = new Task("Write report", null, null);

        task.advance();
        assertThat(task.getStatus()).isEqualTo(TaskStatus.IN_PROGRESS);

        task.advance();
        assertThat(task.getStatus()).isEqualTo(TaskStatus.DONE);

        task.advance();
        assertThat(task.getStatus()).isEqualTo(TaskStatus.DONE);
    }
}
