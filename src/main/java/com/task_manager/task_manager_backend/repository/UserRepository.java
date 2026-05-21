package com.task_manager.task_manager_backend.repository;

import com.task_manager.task_manager_backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {

    Optional<User> findById(Long id);

}
