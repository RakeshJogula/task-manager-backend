package com.task_manager.task_manager_backend.mapper;

import com.task_manager.task_manager_backend.dto.CommentRequestDTO;
import com.task_manager.task_manager_backend.dto.CommentResponseDTO;
import com.task_manager.task_manager_backend.entity.Comment;
import org.springframework.stereotype.Component;

@Component
public class CommentMapper {
    public Comment toEntity(CommentRequestDTO commentRequestDTO){
        Comment comment = new Comment();
        comment.setMessage(commentRequestDTO.getMessage());
        return comment;
    }
    public CommentResponseDTO toCommentResponseDTO(Comment savedComment) {
        CommentResponseDTO commentResponseDTO = new CommentResponseDTO(savedComment.getId(),savedComment.getMessage(),savedComment.getCreatedAt(),savedComment.getTask().getId());
        return commentResponseDTO;
    }
}
