package com.task_manager.task_manager_backend.service;

import com.task_manager.task_manager_backend.dto.CommentRequestDTO;
import com.task_manager.task_manager_backend.dto.CommentResponseDTO;
import com.task_manager.task_manager_backend.entity.Comment;
import com.task_manager.task_manager_backend.entity.Task;
import com.task_manager.task_manager_backend.exception.ResouceNotFoundException;
import com.task_manager.task_manager_backend.mapper.CommentMapper;
import com.task_manager.task_manager_backend.repository.CommentRepository;
import com.task_manager.task_manager_backend.repository.TaskRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class CommentService {

    private final CommentRepository commentRepository;

    private final TaskRepository taskRepository;

    private final CommentMapper commentMapper;



    private static final Logger logger = LoggerFactory.getLogger(CommentService.class);

    public CommentService(CommentRepository commentRepository, TaskRepository taskRepository, CommentMapper commentMapper){
        this.commentRepository = commentRepository;
        this.taskRepository = taskRepository;
        this.commentMapper = commentMapper;
    }

    public CommentResponseDTO createComment(CommentRequestDTO commentRequestDTO,Long taskId){

        // Map In
        Comment comment = mapToEntity(commentRequestDTO);


        // Map Task
        // Check if Task Id sent it Correct or not
        Task task = mapTask(taskId);

        comment.setTask(task);


        // Handler
        applyDefaultValues(comment);


        // save
        Comment savedComment = saveComment(comment);

        //mapout
        return mapToResponse(savedComment);

    }

    private CommentResponseDTO mapToResponse(Comment savedComment) {
        logger.info(" Mapping Entity to Response DTO ");
        return commentMapper.toCommentResponseDTO(savedComment);
    }

    private Comment saveComment(Comment comment) {
        logger.info(" Saving comment {}",comment);
        return commentRepository.save(comment);
    }

    private void applyDefaultValues(Comment comment) {
        comment.setCreatedAt(LocalDateTime.now());
    }

    private Task mapTask(Long taskId) {
        logger.info(" Fetching task details {}",taskId);
        Task task = taskRepository.findById(taskId).orElseThrow(()->new ResouceNotFoundException(" Task Id Incorrect "));
        return  task;
    }

    private Comment mapToEntity(CommentRequestDTO commentRequestDTO) {
        logger.info(" Mapping Comment details - {}",commentRequestDTO);
        return commentMapper.toEntity(commentRequestDTO);
    }

}
