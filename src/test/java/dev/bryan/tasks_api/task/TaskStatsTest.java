package dev.bryan.tasks_api.task;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.entry;

import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;

public class TaskStatsTest {

    @Test
    void countsZeroForEveryStatusWhenThereAreNoTasks() {
        Map<TaskStatus, Long> countByStatus = TaskStats.countByStatus(List.of());
        assertThat(countByStatus).containsExactly(
                Map.entry(TaskStatus.TODO, 0L),
                Map.entry(TaskStatus.IN_PROGRESS, 0L),
                Map.entry(TaskStatus.DONE, 0L));
    }

    @Test
    void countsTasksPerStatus() {
        var tasks = List.of(
                taskIn(TaskStatus.TODO),
                taskIn(TaskStatus.TODO),
                taskIn(TaskStatus.IN_PROGRESS));

        assertThat(TaskStats.countByStatus(tasks))
                .containsExactly(
                        entry(TaskStatus.TODO, 2L),
                        entry(TaskStatus.IN_PROGRESS, 1L),
                        entry(TaskStatus.DONE, 0L));
    }

    @Test
    void countsWhenAllTasksShareOneStatus() {
        var tasks = List.of(
                taskIn(TaskStatus.DONE),
                taskIn(TaskStatus.DONE),
                taskIn(TaskStatus.DONE));

        assertThat(TaskStats.countByStatus(tasks))
                .containsExactly(
                        entry(TaskStatus.TODO, 0L),
                        entry(TaskStatus.IN_PROGRESS, 0L),
                        entry(TaskStatus.DONE, 3L));
    }

    @Test
    void returnsAnUnmodifiableMap() {
        var counts = TaskStats.countByStatus(List.of());

        assertThatThrownBy(() -> counts.put(TaskStatus.TODO, 1L))
                .isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void rendersTheReport() {
        var taskStatusCounts = Map.of(
                TaskStatus.TODO, 5L,
                TaskStatus.IN_PROGRESS, 3L,
                TaskStatus.DONE, 2L);
        String report = TaskStats.render(taskStatusCounts);
        String expectedReport = """
                Task report
                TODO: 5
                IN_PROGRESS: 3
                DONE: 2
                """;
        assertThat(report).isEqualTo(expectedReport);
    }

    @Test
    void rendersMissingStatusesAsZero() {
        var partialCounts = Map.of(TaskStatus.DONE, 2L);

        String report = TaskStats.render(partialCounts);

        assertThat(report).isEqualTo("""
                Task report
                TODO: 0
                IN_PROGRESS: 0
                DONE: 2
                """);
    }

    @Test
    void rendersEveryStatusDefinedInTheEnum() {
        var report = TaskStats.render(TaskStats.countByStatus(List.of()));

        for (var status : TaskStatus.values()) {
            assertThat(report).contains(status.name() + ": ");
        }
    }

    private static Task taskIn(TaskStatus target) {
        var task = new Task("Task in " + target, null, null);
        while (task.getStatus() != target) {
            task.advance();
        }
        return task;
    }
}
