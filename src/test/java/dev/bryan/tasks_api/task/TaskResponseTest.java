package dev.bryan.tasks_api.task;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

public class TaskResponseTest {

    @Test
    void testFrom() {
        var task = new Task("Test Task", "Description", null);
        var response = TaskResponse.from(task);
        assertThat(response.id()).isNull();
        assertThat(response.title()).isEqualTo("Test Task");
        assertThat(response.description()).isEqualTo("Description");
        assertThat(response.dueDate()).isNull();
        assertThat(response.status()).isEqualTo(TaskStatus.TODO);
    }
}
