package dev.bryan.tasks_api.task;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.transaction.annotation.Transactional;

import dev.bryan.tasks_api.TestContainersConfiguration;
import jakarta.persistence.EntityManager;

@SpringBootTest(properties = "spring.jpa.show-sql=true")
@Import(TestContainersConfiguration.class)
@Transactional // each test rolls back, so tests don't affect each other
class TaskServiceTest {

    @Autowired
    TaskService taskService;

    @Autowired
    TaskRepository taskRepository;

    @Autowired
    EntityManager entityManager;

    @Test
    void createsTask() {
        TaskResponse taskResponse = taskService.create(new CreateTaskRequest("Test Task", "Description", null));
        assertThat(taskResponse.id()).isNotNull();
        assertThat(taskResponse.title()).isEqualTo("Test Task");
        assertThat(taskResponse.description()).isEqualTo("Description");
        assertThat(taskResponse.status()).isEqualTo(TaskStatus.TODO);
        assertThat(taskResponse.createdAt()).isNotNull();
        assertThat(taskResponse.updatedAt()).isNotNull();
    }

    @Test
    void persistsTheTask() {
        LocalDate dueDate = LocalDate.now().plusDays(7);
        TaskResponse taskResponse = taskService.create(new CreateTaskRequest("Test Task", "Description", dueDate));

        entityManager.flush();
        entityManager.clear(); // forget cached entities so the next read goes to the database

        Task task = taskRepository.findById(taskResponse.id())
                .orElseThrow(() -> new AssertionError("Task not found"));
        assertThat(task.getTitle()).isEqualTo("Test Task");
        assertThat(task.getDescription()).isEqualTo("Description");
        assertThat(task.getStatus()).isEqualTo(TaskStatus.TODO);
        assertThat(task.getDueDate()).isEqualTo(dueDate);
        assertThat(task.getCreatedAt()).isNotNull();
    }

    @Test
    void listEmptyTasks() {
        List<TaskSummary> tasks = taskService.list();
        assertThat(tasks).isEmpty();
    }

    @Test
    void listsNewestFirst() {
        TaskResponse first = taskService.create(new CreateTaskRequest("Test Task", "Description", null));
        TaskResponse second = taskService.create(new CreateTaskRequest("Test Task", "Description", null));

        List<TaskSummary> tasks = taskService.list();
        assertThat(tasks).hasSize(2);
        assertThat(taskService.list())
                .extracting(TaskSummary::id)
                .containsExactly(second.id(), first.id());
    }
}
