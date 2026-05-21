package com.task_manager.task_manager_backend.service;

import com.task_manager.task_manager_backend.controller.TaskController;
import com.task_manager.task_manager_backend.dto.TaskRequestDTO;
import com.task_manager.task_manager_backend.dto.TaskResponseDTO;
import com.task_manager.task_manager_backend.entity.Task;
import com.task_manager.task_manager_backend.entity.User;
import com.task_manager.task_manager_backend.enums.TaskStatus;
import com.task_manager.task_manager_backend.exception.ResouceNotFoundException;
import com.task_manager.task_manager_backend.mapper.TaskMapper;
import com.task_manager.task_manager_backend.repository.TaskRepository;
import com.task_manager.task_manager_backend.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class TaskService {
    private final TaskRepository taskRepository;

    private final UserRepository userRepository;

    private final TaskMapper taskMapper;
    private static final Logger logger = LoggerFactory.getLogger(TaskService.class);

    public TaskService(TaskRepository taskRepository, UserRepository userRepository, TaskMapper taskMapper) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
        this.taskMapper = taskMapper;
    }

    // DB save success , response failure --> Partial persistance
    @Transactional
    public TaskResponseDTO createTask(TaskRequestDTO taskRequestDTO) {
        //Map In
        Task task = mapToEntity(taskRequestDTO);

        //Map User
        User user = mapUser(taskRequestDTO.getUserId());


        //Handler
        applyDefaultValues(task);

        // check if user is not null
        Task savedTask = null;

        //call
        if (user.getId() != null) {
            task.setUser(user);
            savedTask = saveTask(task);
        }

        //mapout
        return mapToResponse(savedTask);
    }

    private User mapUser(Long userId) {
        logger.info("Fetching User detail - {} ", userId);
        User user = userRepository.findById(userId).orElseThrow(() -> new ResouceNotFoundException("User not found"));
        return user;
    }

    private Task mapToEntity(TaskRequestDTO taskRequestDTO) {
        logger.info("Mapping request to entity {} ", taskRequestDTO);
        return taskMapper.toEntity(taskRequestDTO);
    }

    private void applyDefaultValues(Task task) {
        logger.info("Applying default values {}", task);
        task.setTaskStatus(TaskStatus.PENDING);
        task.setCreatedAt(LocalDateTime.now());
        task.setDueDate(LocalDateTime.now());
    }

    private Task saveTask(Task task) {
        logger.info("Saving task to DB {}", task);
        return taskRepository.save(task);
    }

    private TaskResponseDTO mapToResponse(Task task) {
        logger.info("Mapping entity to response DTO");
        return taskMapper.toTaskResponseDTO(task);
    }

    @Transactional
    public TaskResponseDTO updateTask(Long id, TaskRequestDTO taskRequestDTO) {
        /*why are we not using optional
        Optional = wrapper (may or may not contain value)
        Task     = actual object (guaranteed value)
         Optional<Task> task = taskRepository.findById(id);
         in service we want
         Either:
           ✔ valid Task
               OR
            ❌ throw error
         */
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResouceNotFoundException("Task not found with id " + id));
        User user = mapUser(taskRequestDTO.getUserId());
        task.setUser(user);
        task.setTitle(taskRequestDTO.getTitle());
        task.setDescription(taskRequestDTO.getDescription());
        task.setUpdatedAt(LocalDateTime.now());
        task.setPriority(taskRequestDTO.getPriority());
        task.setTaskStatus(taskRequestDTO.getTaskStatus());
        task.setDueDate(taskRequestDTO.getDuedate());
        Task updated = saveTask(task);
        return mapToResponse(updated);
    }

    public Page<TaskResponseDTO> getTaskByStatus(TaskStatus taskStatus, Pageable pageable) {
        // Page <Task> has List<Task> , total elements, total pages
        Page<Task> tasks;

        if (taskStatus != null) {
            tasks = taskRepository.findByTaskStatus(taskStatus, pageable);
        } else {
            tasks = taskRepository.findAll(pageable);
        }

        List<TaskResponseDTO> responseDTOList = new ArrayList<>();
        for (Task task : tasks.getContent()) {
            responseDTOList.add(taskMapper.toTaskResponseDTO(task));
        }
        return new PageImpl<>(
                responseDTOList,
                pageable,
                tasks.getTotalElements()
        );


    }


    public String deleteTask(Long id) {
        if (id != null) {
            Task task = taskRepository.findById(id).orElseThrow(RuntimeException::new);
            taskRepository.delete(task);
            return "Task deleted";
        } else {
            return " Task Id not found";
        }
    }
}
