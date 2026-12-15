package dev.bryan.tasks_api.task;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.assertj.core.api.Assertions.assertThatNullPointerException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class TaskSummaryTest {
    @Test
    void acceptsValidValues() {
        var summary = new TaskSummary(1L, "Test Task", TaskStatus.TODO);
        assertThat(summary.id()).isEqualTo(1L);
        assertThat(summary.title()).isEqualTo("Test Task");
        assertThat(summary.status()).isEqualTo(TaskStatus.TODO);
    }

    @ParameterizedTest
    @ValueSource(strings = { "", "   " })
    void rejectsBlankTitle() {
        assertThatIllegalArgumentException().isThrownBy(() -> new TaskSummary(1L, "", TaskStatus.TODO))
                .withMessage("title must not be blank");

    }

    @Test
    void rejectsNullTitle() {
        assertThatNullPointerException().isThrownBy(() -> new TaskSummary(1L, null, TaskStatus.TODO))
                .withMessage("title must not be null");

    }

    @Test
    void rejectsNullTaskStatus() {
        assertThatNullPointerException().isThrownBy(() -> {
            new TaskSummary(1L, "Test Task", null);
        })
                .withMessage("status must not be null");
    }

    @Test
    void testFromTask() {
        var task = new Task("Test Task", "Description", null);
        assertThat(TaskSummary.from(task)).isEqualTo(new TaskSummary(null, "Test Task", TaskStatus.TODO));
    }
}
