package com.task_manager.task_manager_backend.service;

import com.task_manager.task_manager_backend.dto.UserRequestDTO;
import com.task_manager.task_manager_backend.dto.UserResponseDTO;
import com.task_manager.task_manager_backend.entity.User;
import com.task_manager.task_manager_backend.mapper.UserMapper;
import com.task_manager.task_manager_backend.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;



@Service
public class UserService {

    private final UserRepository userRepository;

    private final UserMapper userMapper;

    private static final Logger logger = LoggerFactory.getLogger(UserService.class);

    public UserService(UserRepository userRepository,UserMapper userMapper){
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }


    public UserResponseDTO createUser(UserRequestDTO userRequestDTO){

        //Map In
        User user = mapToEntity(userRequestDTO);

        //Handler
        // Not applicable is it needed?

        //call
        User newUser = saveUser(user);

        //mapout

        return mapToResponseDTO(newUser);

    }

    private UserResponseDTO mapToResponseDTO(User newUser) {
        logger.info(" Map Response to DTO {}",newUser);
        return userMapper.toUserResponseDTO(newUser);
    }

    private User saveUser(User user) {
        logger.info(" Saving user to Db {}",user);
        return userRepository.save(user);
    }

    private User mapToEntity(UserRequestDTO userRequestDTO) {
        logger.info(" Map Request to Entity {}",userRequestDTO);
        return userMapper.toEntity(userRequestDTO);
    }


}
