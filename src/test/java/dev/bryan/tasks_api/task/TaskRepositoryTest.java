package dev.bryan.tasks_api.task;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.simple.JdbcClient;

import dev.bryan.tasks_api.TestcontainersConfiguration;
import jakarta.transaction.Transactional;

@SpringBootTest
@Import(TestcontainersConfiguration.class)
@Transactional // each test rolls back, so tests don't affect each other
public class TaskRepositoryTest {

    @Autowired
    TaskRepository taskRepository;

    @Autowired
    JdbcClient jdbcClient;

    @Test
    void flywayAppliedTheMigration(){
        var applied = jdbcClient.sql("""
                SELECT count(*) FROM flyway_schema_history WHERE success
                """).query(Integer.class).single();

        assertThat(applied).isEqualTo(1);
    }

    @Test
    void savesATaskWithDefaults(){
        
        var saved = taskRepository.saveAndFlush(new Task("Write roadmap",  null, null));

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getStatus()).isEqualTo(TaskStatus.TODO);
        assertThat(saved.getCreatedAt()).isNotNull();
    }

    @Test
    void findsTasksByStatus() {
        taskRepository.saveAndFlush(new Task("First",  null, null));

        assertThat(taskRepository.findByStatus(TaskStatus.TODO)).hasSize(1);
        assertThat(taskRepository.findByStatus(TaskStatus.DONE)).isEmpty();
    }
    
}
