package dev.bryan.tasks_api.task;

import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public final class TaskStats {

    private TaskStats() {
        // utility class: no instances
    }

    static Map<TaskStatus, Long> countByStatus(List<Task> tasks) {
        Map<TaskStatus, Long> counts = tasks.stream()
                .collect(Collectors.groupingBy(Task::getStatus, () -> new EnumMap<>(TaskStatus.class),
                        Collectors.counting()));
        for (TaskStatus status : TaskStatus.values()) {
            counts.putIfAbsent(status, 0L);
        }
        return Collections.unmodifiableMap(counts);
    }

    static String render(Map<TaskStatus, Long> counts) {
        var report = new StringBuilder("Task report\n");
        for (TaskStatus status : TaskStatus.values()) {
            report.append(status.name())
                    .append(": ")
                    .append(counts.getOrDefault(status, 0L))
                    .append('\n');
        }
        return report.toString();
    }
}
