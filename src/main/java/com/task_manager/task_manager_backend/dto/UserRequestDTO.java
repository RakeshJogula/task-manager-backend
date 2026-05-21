package com.task_manager.task_manager_backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class UserRequestDTO {

    @NotBlank(message = "Name is Required ")
    @Size(max = 100, message = "name too long")
    private String name;

    @NotBlank(message = "Email is Required")
    @Size(max = 100, message = "email too long")
    private String email;
}
