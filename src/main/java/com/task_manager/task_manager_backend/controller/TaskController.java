package com.task_manager.task_manager_backend.controller;

import com.task_manager.task_manager_backend.dto.TaskRequestDTO;
import com.task_manager.task_manager_backend.dto.TaskResponseDTO;
import com.task_manager.task_manager_backend.enums.TaskStatus;
import com.task_manager.task_manager_backend.exception.GlobalExceptionHandler;
import com.task_manager.task_manager_backend.service.TaskService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService service;
    private static final Logger logger = LoggerFactory.getLogger(TaskController.class);

    public TaskController(TaskService service) {
        this.service = service;
    }

    /*
    We return ResponseDTO to avoid exposing internal entity structure and to control API response
     */
    @RequestMapping(method = RequestMethod.POST)
    public ResponseEntity<TaskResponseDTO> CreateTask(@Valid @RequestBody TaskRequestDTO requestDTO){
         logger.info("Create Task API is called with title {} ",requestDTO.getTitle());
         logger.debug("Full Request Payload {} ",requestDTO);
         TaskResponseDTO taskResponseDTO = service.createTask(requestDTO);
         return ResponseEntity.status(HttpStatus.CREATED).body(taskResponseDTO);
    }

    @RequestMapping(method = RequestMethod.GET)
    public Page<TaskResponseDTO> getTask(@RequestParam(required = false)TaskStatus taskStatus, Pageable pageable){
            logger.info("Get Task API is called - filter task by status {}",taskStatus);
            return service.getTaskByStatus(taskStatus, pageable);
    }

    //update API
    @RequestMapping(method=RequestMethod.PUT,path = "/{id}")
    public ResponseEntity<TaskResponseDTO> updateTask(@PathVariable Long id, @Valid @RequestBody TaskRequestDTO requestDTO){
        logger.info("Update Task API is called , Updating Task with id {}",id);
        TaskResponseDTO taskResponseDTO = service.updateTask(id,requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(taskResponseDTO);
    }

    @RequestMapping(method=RequestMethod.DELETE,path="/{id}")
    public String deleteTask(@PathVariable Long id){
        logger.info("Delete Task API is called , Deleting Task with id {}",id);
        return service.deleteTask(id);
    }

}
