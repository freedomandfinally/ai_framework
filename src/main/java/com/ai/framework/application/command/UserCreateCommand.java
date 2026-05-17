package com.ai.framework.application.command;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

import lombok.Data;

@Data
public class UserCreateCommand {

    @NotBlank(message = "username is required")
    @Size(max = 64, message = "username max length is 64")
    private String username;

    @Email(message = "invalid email format")
    private String email;
}
