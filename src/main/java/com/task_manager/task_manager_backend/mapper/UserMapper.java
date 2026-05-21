package com.task_manager.task_manager_backend.mapper;

import com.task_manager.task_manager_backend.dto.UserRequestDTO;
import com.task_manager.task_manager_backend.dto.UserResponseDTO;
import com.task_manager.task_manager_backend.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public User toEntity(UserRequestDTO userRequestDTO){
        User user = new User();
        user.setName(userRequestDTO.getName());
        user.setEmail(userRequestDTO.getEmail());
        return user;
    }

    public UserResponseDTO toUserResponseDTO(User user){
        return new UserResponseDTO(user.getId(),user.getName(),user.getEmail());

    }

}
