
package com.example.taskmanagement.service;

import com.example.taskmanagement.dto.*;
import com.example.taskmanagement.exception.TaskNotFoundException;
import com.example.taskmanagement.model.Task;
import com.example.taskmanagement.model.TaskStatus;
import com.example.taskmanagement.repository.TaskRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskService taskService;

    private Task task;

    @BeforeEach
    void setUp() {

        task = new Task();
        task.setId(1L);
        task.setTitle("Learn Spring Boot");
        task.setDescription("Build REST API");
        task.setStatus(TaskStatus.PENDING);
    }

    @Test
    void createTask_shouldCreateTaskSuccessfully() {

        CreateTaskRequest request = new CreateTaskRequest(
                "Learn Spring Boot",
                "Build REST API",
                null
        );

        when(taskRepository.save(any(Task.class)))
                .thenAnswer(invocation -> {
                    Task saved = invocation.getArgument(0);
                    saved.setId(1L);
                    return saved;
                });

        TaskResponse response =
                taskService.createTask(request);

        assertEquals(1L, response.id());
        assertEquals("Learn Spring Boot", response.title());
        assertEquals(TaskStatus.PENDING, response.status());
        assertNotNull(response.createdAt());
        assertNotNull(response.updatedAt());

        verify(taskRepository).save(any(Task.class));
    }

    @Test
    void getAllTasks_shouldReturnAllTasks() {

        when(taskRepository.findAll())
                .thenReturn(List.of(task));

        List<TaskResponse> response =
                taskService.getAllTasks();

        assertEquals(1, response.size());
        assertEquals("Learn Spring Boot",
                response.get(0).title());

        verify(taskRepository).findAll();
    }

    @Test
    void getTaskById_shouldReturnTask() {

        when(taskRepository.findById(1L))
                .thenReturn(Optional.of(task));

        TaskResponse response =
                taskService.getTaskById(1L);

        assertEquals(1L, response.id());
        assertEquals("Learn Spring Boot", response.title());

        verify(taskRepository).findById(1L);
    }

    @Test
    void getTaskById_shouldThrowExceptionWhenNotFound() {

        when(taskRepository.findById(100L))
                .thenReturn(Optional.empty());

        assertThrows(
                TaskNotFoundException.class,
                () -> taskService.getTaskById(100L)
        );
    }

    @Test
    void updateTask_shouldUpdateTaskSuccessfully() {

        UpdateTaskRequest request = new UpdateTaskRequest(
                "Updated Title",
                "Updated Description",
                null
        );

        when(taskRepository.findById(1L))
                .thenReturn(Optional.of(task));

        TaskResponse response =
                taskService.updateTask(1L, request);

        assertEquals("Updated Title", response.title());
        assertEquals("Updated Description", response.description());
        assertNotNull(response.updatedAt());

        verify(taskRepository).findById(1L);
    }

    @Test
    void updateTaskStatus_shouldUpdateStatusSuccessfully() {

        when(taskRepository.findById(1L))
                .thenReturn(Optional.of(task));

        TaskResponse response =
                taskService.updateTaskStatus(
                        1L,
                        TaskStatus.COMPLETED
                );

        assertEquals(TaskStatus.COMPLETED, response.status());

        verify(taskRepository).findById(1L);
    }

    @Test
    void deleteTask_shouldDeleteSuccessfully() {

        when(taskRepository.findById(1L))
                .thenReturn(Optional.of(task));

        taskService.deleteTask(1L);

        verify(taskRepository).delete(task);
    }

    @Test
    void deleteTask_shouldThrowExceptionWhenNotFound() {

        when(taskRepository.findById(100L))
                .thenReturn(Optional.empty());

        assertThrows(
                TaskNotFoundException.class,
                () -> taskService.deleteTask(100L)
        );

        verify(taskRepository, never()).delete(any());
    }
}
