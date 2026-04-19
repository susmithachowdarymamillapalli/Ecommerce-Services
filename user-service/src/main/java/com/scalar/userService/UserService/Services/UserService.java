package com.scalar.userService.UserService.Services;

import com.scalar.userService.UserService.Models.Token;
import com.scalar.userService.UserService.Models.User;

public interface UserService {
    User signUp(String name, String email, String password);
    Token login(String email, String password);
    User validate(String token);
    void logout(String token);
}
