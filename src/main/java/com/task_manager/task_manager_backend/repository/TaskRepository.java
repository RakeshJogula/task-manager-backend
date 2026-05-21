package com.task_manager.task_manager_backend.repository;

import com.task_manager.task_manager_backend.entity.Task;

import com.task_manager.task_manager_backend.enums.TaskStatus;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    Page<Task> findByTaskStatus(TaskStatus status, Pageable pageable);

}
