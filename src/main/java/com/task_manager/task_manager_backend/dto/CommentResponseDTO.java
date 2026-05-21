package com.task_manager.task_manager_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
public class CommentResponseDTO {

    private Long id;
    private String message;
    private LocalDateTime createdAt;
    private Long taskId;

}
