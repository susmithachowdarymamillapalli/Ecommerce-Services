package com.scalar.userService.UserService.DTOs;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LogoutRequestDto {
    @NotBlank(message = "Token is required")
    private String token;
}
