package dev.bryan.tasks_api.task;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

@WebMvcTest(TaskController.class)
public class TaskControllerTest {

    @Autowired
    MockMvcTester mvc;

    @MockitoBean
    TaskService taskService;

    @Test
    void listTasks() {
        when(taskService.list()).thenReturn(List.of(new TaskSummary(1L, "Task 1", TaskStatus.TODO),
                new TaskSummary(2L, "Task 2", TaskStatus.IN_PROGRESS)));

        assertThat(mvc.get().uri("/tasks")).hasStatusOk().bodyJson().isLenientlyEqualTo(
                """
                            [
                                {
                                    "id": 1,
                                    "title": "Task 1",
                                    "status": "TODO"
                                },
                                {
                                    "id": 2,
                                    "title": "Task 2",
                                    "status": "IN_PROGRESS"
                                }
                            ]
                        """);
    }

    @Test
    void listTasksEmptyList() {
        when(taskService.list()).thenReturn(List.of());

        assertThat(mvc.get().uri("/tasks")).hasStatusOk().bodyJson().extractingPath("$").isEmpty();
    }

    @Test
    void createsTaskAndReturnsItsLocation() {
        var dueDate = LocalDate.of(2026, 10, 7);
        var createdAt = Instant.parse("2026-10-07T10:00:00Z");
        var request = new CreateTaskRequest("Task 1", "Task 1 Description", dueDate);
        when(taskService.create(request)).thenReturn(new TaskResponse(
                1L, "Task 1", "Task 1 Description", TaskStatus.TODO, dueDate, createdAt, createdAt));

        assertThat(mvc.post().uri("/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"title": "Task 1", "description": "Task 1 Description", "dueDate": "2026-10-07"}
                        """))
                .hasStatus(HttpStatus.CREATED)
                .hasHeader("Location", "http://localhost/tasks/1")
                .bodyJson().isStrictlyEqualTo("""
                        {
                          "id": 1,
                          "title": "Task 1",
                          "description": "Task 1 Description",
                          "status": "TODO",
                          "dueDate": "2026-10-07",
                          "createdAt": "2026-10-07T10:00:00Z",
                          "updatedAt": "2026-10-07T10:00:00Z"
                        }
                        """);

        verify(taskService).create(request);
    }
}
