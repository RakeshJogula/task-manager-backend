package com.task_manager.task_manager_backend.controller;

import com.task_manager.task_manager_backend.dto.CommentRequestDTO;
import com.task_manager.task_manager_backend.dto.CommentResponseDTO;
import com.task_manager.task_manager_backend.service.CommentService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tasks/{taskId}/comments")
public class CommentController {

    private final CommentService commentService;

    private static final Logger logger = LoggerFactory.getLogger(CommentController.class);

    public CommentController(CommentService commentService){
        this.commentService = commentService;
    }

    @RequestMapping(method=RequestMethod.POST)
    public ResponseEntity<CommentResponseDTO> createComment(@Valid @RequestBody CommentRequestDTO commentRequestDTO, @PathVariable Long taskId){
       logger.info(" Create Comment API is called for Task Id {} ",taskId);
       CommentResponseDTO commentResponseDTO =commentService.createComment(commentRequestDTO,taskId);
       return ResponseEntity.status(HttpStatus.CREATED).body(commentResponseDTO);
    }



}
