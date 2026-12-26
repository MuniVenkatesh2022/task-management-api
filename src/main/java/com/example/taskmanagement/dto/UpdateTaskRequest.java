package com.example.taskmanagement.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
public record UpdateTaskRequest(
    @NotBlank(message = "Title is required") @Size(max = 120) String title,
    @Size(max = 1000) String description,
    LocalDate dueDate
) {}
