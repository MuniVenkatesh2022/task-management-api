package com.example.taskmanagement.dto;
import com.example.taskmanagement.model.TaskStatus;
import java.time.LocalDate;
import java.time.LocalDateTime;
public record TaskResponse(Long id, String title, String description, TaskStatus status,
                           LocalDate dueDate, LocalDateTime createdAt, LocalDateTime updatedAt) {}
