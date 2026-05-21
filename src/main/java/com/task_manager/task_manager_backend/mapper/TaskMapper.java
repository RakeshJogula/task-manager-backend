package com.task_manager.task_manager_backend.mapper;

import com.task_manager.task_manager_backend.dto.TaskRequestDTO;
import com.task_manager.task_manager_backend.dto.TaskResponseDTO;
import com.task_manager.task_manager_backend.entity.Task;
import com.task_manager.task_manager_backend.enums.TaskStatus;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class TaskMapper {

    public Task toEntity(TaskRequestDTO requestDTO) {
        Task task = new Task();
        task.setTitle(requestDTO.getTitle());
        task.setDescription(requestDTO.getDescription());
        task.setPriority(requestDTO.getPriority());
        task.setDueDate(requestDTO.getDuedate());
        task.setTaskStatus(requestDTO.getTaskStatus());
        task.setCreatedAt(requestDTO.getDuedate());
        return task;
    }

    public TaskResponseDTO toTaskResponseDTO(Task task) {
        String name = task.getUser() != null  ? task.getUser().getName() : "Unassigned";
        LocalDateTime updated = task.getUser() != null  ? task.getUpdatedAt() : null;

        return new TaskResponseDTO(task.getId(), task.getTitle(), task.getDescription(),
                task.getPriority(), task.getTaskStatus(), task.getDueDate(), name, task.getCreatedAt(),updated);
    }

}
