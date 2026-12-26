
package com.example.taskmanagement.contoller;

import com.example.taskmanagement.controller.TaskController;
import com.example.taskmanagement.dto.*;
import com.example.taskmanagement.exception.GlobalExceptionHandler;
import com.example.taskmanagement.exception.TaskNotFoundException;
import com.example.taskmanagement.model.TaskStatus;
import com.example.taskmanagement.service.TaskService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class TaskControllerTest {

    @Mock
    private TaskService taskService;

    @InjectMocks
    private TaskController taskController;

    private MockMvc mockMvc;

    private TaskResponse taskResponse;

    @BeforeEach
    void setUp() {

        mockMvc = MockMvcBuilders
                .standaloneSetup(taskController)
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();

        taskResponse = new TaskResponse(
                1L,
                "Learn Spring Boot",
                "Build REST API",
                TaskStatus.PENDING,
                null,
                null,
                null
        );
    }

    @Test
    void createTask_shouldReturn201() throws Exception {

        when(taskService.createTask(any(CreateTaskRequest.class)))
                .thenReturn(taskResponse);

        mockMvc.perform(post("/api/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "title": "Learn Spring Boot",
                                    "description": "Build REST API"
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title")
                        .value("Learn Spring Boot"))
                .andExpect(jsonPath("$.status")
                        .value("PENDING"));
    }

    @Test
    void getAllTasks_shouldReturn200() throws Exception {

        when(taskService.getAllTasks())
                .thenReturn(List.of(taskResponse));

        mockMvc.perform(get("/api/tasks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].title")
                        .value("Learn Spring Boot"));
    }

    @Test
    void getTaskById_shouldReturn200() throws Exception {

        when(taskService.getTaskById(1L))
                .thenReturn(taskResponse);

        mockMvc.perform(get("/api/tasks/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void updateTask_shouldReturn200() throws Exception {

        when(taskService.updateTask(
                eq(1L),
                any(UpdateTaskRequest.class)))
                .thenReturn(taskResponse);

        mockMvc.perform(put("/api/tasks/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "title": "Updated Task",
                                    "description": "Updated description"
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void updateTaskStatus_shouldReturn200() throws Exception {

        TaskResponse completedTask = new TaskResponse(
                1L,
                "Learn Spring Boot",
                "Build REST API",
                TaskStatus.COMPLETED,
                null,
                null,
                null
        );

        when(taskService.updateTaskStatus(
                1L, TaskStatus.COMPLETED))
                .thenReturn(completedTask);

        mockMvc.perform(patch("/api/tasks/1/status")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "status": "COMPLETED"
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status")
                        .value("COMPLETED"));
    }

    @Test
    void deleteTask_shouldReturn204() throws Exception {

        doNothing().when(taskService).deleteTask(1L);

        mockMvc.perform(delete("/api/tasks/1"))
                .andExpect(status().isNoContent());

        verify(taskService).deleteTask(1L);
    }

    @Test
    void createTask_shouldReturn400WhenTitleIsEmpty()
            throws Exception {

        mockMvc.perform(post("/api/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "title": "",
                                    "description": "Test"
                                }
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message")
                        .value("Validation failed"))
                .andExpect(jsonPath("$.validationErrors.title")
                        .exists());

        verifyNoInteractions(taskService);
    }

    @Test
    void getTaskById_shouldReturn404WhenNotFound()
            throws Exception {

        when(taskService.getTaskById(100L))
                .thenThrow(new TaskNotFoundException(100L));

        mockMvc.perform(get("/api/tasks/100"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message")
                        .value("Task not found with id: 100"));
    }
}
