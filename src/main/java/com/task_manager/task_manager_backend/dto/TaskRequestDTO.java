package com.task_manager.task_manager_backend.dto;

import com.task_manager.task_manager_backend.entity.User;
import com.task_manager.task_manager_backend.enums.Priority;
import com.task_manager.task_manager_backend.enums.TaskStatus;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
// Request can be mutable here to change use setter or default constructor
public class TaskRequestDTO {

    @NotBlank(message = "Title is required")
    @Size(max = 100, message = "Title cannot exceed 100 characters")
    private String title;

    @Size(max = 500, message = "Description too long")
    private String description;

    @NotNull(message = "Priority must be provided")
    private Priority priority;

    @NotNull(message = "Status must be provided")
    private TaskStatus taskStatus;

    @FutureOrPresent(message = "Due date must be today or future")
    @NotNull(message = "Due date must be provided")
    private LocalDateTime duedate;

    @NotNull(message = "User Id is required")
    private Long userId;
}
