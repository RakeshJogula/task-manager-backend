package com.task_manager.task_manager_backend.controller;

import com.task_manager.task_manager_backend.dto.TaskResponseDTO;
import com.task_manager.task_manager_backend.dto.UserRequestDTO;
import com.task_manager.task_manager_backend.dto.UserResponseDTO;
import com.task_manager.task_manager_backend.service.UserService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    private static final Logger logger = LoggerFactory.getLogger(UserController.class);


    public UserController(UserService userService){
        this.userService = userService;
    }

    @RequestMapping(method = RequestMethod.POST)
    public ResponseEntity<UserResponseDTO> createUser(@Valid @RequestBody UserRequestDTO userRequestDTO){
        logger.info("Create User API is called with name {} ",userRequestDTO.getName());
        logger.debug("Full Request Payload {} ",userRequestDTO);
        UserResponseDTO userResponseDTO = userService.createUser(userRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(userResponseDTO);
    }


}
