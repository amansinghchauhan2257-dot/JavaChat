
package com.example.JavaChat.controller;
import com.example.JavaChat.dto.UserResponse;
import com.example.JavaChat.dto.RegisterRequest;
import com.example.JavaChat.dto.LoginRequest;
import com.example.JavaChat.service.UserService;
import org.springframework.web.bind.annotation.*;
import com.example.JavaChat.dto.LoginResponse;
import jakarta.validation.Valid;
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public UserResponse registerUser(@Valid @RequestBody RegisterRequest request) {
        return userService.registerUser(request);
    }


    @PostMapping("/login")
    public LoginResponse loginUser(
            @RequestBody LoginRequest request) {

        return userService.loginUser(request);
    }
}

