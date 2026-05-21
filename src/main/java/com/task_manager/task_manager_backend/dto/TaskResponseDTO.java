package com.task_manager.task_manager_backend.dto;

import com.task_manager.task_manager_backend.enums.Priority;
import com.task_manager.task_manager_backend.enums.TaskStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/*
 IF we use setter - Object can be modified anytime after creation from anywhere that has access.

 👉 Higher chance of accidental modification.

 With Constructor-Only (Immutable Style)
new TaskResponseDTO(1L, "Task");
Values are fixed during object creation.
After object is created:

no setters
no modification possible

👉 Controlled initialization + safer object state

Using setters makes DTO mutable, so values can be modified accidentally after object creation.
Constructor-based DTOs initialize values only once during creation, making the response object safer and more predictable.

 */
@Getter
@AllArgsConstructor
public class TaskResponseDTO {

    private Long id;
    private String title;
    private String description;
    private Priority priority;
    private TaskStatus taskStatus;
    private LocalDateTime dueDate;
    private String userName;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
