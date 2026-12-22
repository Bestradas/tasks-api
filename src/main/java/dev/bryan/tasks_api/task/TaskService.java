package dev.bryan.tasks_api.task;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
class TaskService {

    private final TaskRepository taskRepository;

    @Transactional
    TaskResponse create(CreateTaskRequest request) {
        return TaskResponse
                .from(taskRepository.save(new Task(request.title(), request.description(), request.dueDate())));
    }

    @Transactional(readOnly = true)
    List<TaskSummary> list() {
        return taskRepository.findAll(Sort.by(Sort.Direction.DESC, "id")).stream().map(TaskSummary::from).toList();
    }

}
