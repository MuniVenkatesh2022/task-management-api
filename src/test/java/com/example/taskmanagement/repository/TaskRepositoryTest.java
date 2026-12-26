
package com.example.taskmanagement.repository;

import com.example.taskmanagement.model.Task;
import com.example.taskmanagement.model.TaskStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class TaskRepositoryTest {

    private TaskRepository taskRepository;

    @BeforeEach
    void setUp() {
        taskRepository = new TaskRepository();
    }

    private Task createTask(String title) {
        Task task = new Task();
        task.setTitle(title);
        task.setDescription("Test description");
        task.setStatus(TaskStatus.PENDING);
        return task;
    }

    @Test
    void saveTask_shouldGenerateIdAndStoreTask() {

        Task task = createTask("Learn Java");

        Task savedTask = taskRepository.save(task);

        assertNotNull(savedTask.getId());
        assertEquals(1L, savedTask.getId());
        assertEquals(1, taskRepository.findAll().size());
    }

    @Test
    void saveMultipleTasks_shouldGenerateUniqueIds() {

        Task task1 = createTask("Task One");
        Task task2 = createTask("Task Two");

        taskRepository.save(task1);
        taskRepository.save(task2);

        assertEquals(1L, task1.getId());
        assertEquals(2L, task2.getId());
    }

    @Test
    void findAll_shouldReturnAllTasks() {

        taskRepository.save(createTask("Task One"));
        taskRepository.save(createTask("Task Two"));

        List<Task> tasks = taskRepository.findAll();

        assertEquals(2, tasks.size());
    }

    @Test
    void findById_shouldReturnTaskWhenExists() {

        Task task = taskRepository.save(createTask("Learn Spring Boot"));

        Optional<Task> result =
                taskRepository.findById(task.getId());

        assertTrue(result.isPresent());
        assertEquals("Learn Spring Boot",
                result.get().getTitle());
    }

    @Test
    void findById_shouldReturnEmptyWhenTaskDoesNotExist() {

        Optional<Task> result =
                taskRepository.findById(100L);

        assertTrue(result.isEmpty());
    }

    @Test
    void delete_shouldRemoveTaskFromCollection() {

        Task task = taskRepository.save(createTask("Delete Me"));

        taskRepository.delete(task);

        assertTrue(taskRepository.findAll().isEmpty());
        assertTrue(taskRepository.findById(task.getId()).isEmpty());
    }
}
