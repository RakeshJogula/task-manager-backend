package com.task_manager.task_manager_backend.repository;

import com.task_manager.task_manager_backend.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/*
* SELECT *
FROM comments
WHERE task_id = ?
* */

public interface CommentRepository extends JpaRepository<Comment,Long> {
    List<Comment> findByTaskId(Long taskId);
}
