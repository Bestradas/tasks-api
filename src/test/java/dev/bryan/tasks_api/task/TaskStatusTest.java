package dev.bryan.tasks_api.task;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;


public class TaskStatusTest {

    @Test
    void advancesThroughTheWorkflowAndStopsAtDone( ){
        assertThat(TaskStatus.TODO.next()).isEqualTo(TaskStatus.IN_PROGRESS);
        assertThat(TaskStatus.IN_PROGRESS.next()).isEqualTo(TaskStatus.DONE);
        assertThat(TaskStatus.DONE.next()).isEqualTo(TaskStatus.DONE);
    }
    
}
