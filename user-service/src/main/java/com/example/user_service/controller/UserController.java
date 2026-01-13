package com.example.user_service.controller;

import com.example.user_service.DTO.request.UpdateUserRequest;
import com.example.user_service.DTO.request.UserRegisterEvent;
import com.example.user_service.DTO.response.ApiResponse;
import com.example.user_service.entity.User;
import com.example.user_service.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<List<User>> getUsers() {
        return userService.getAllUsers();
    }

    @PostMapping
    public ResponseEntity<ApiResponse> addUser(@RequestBody UserRegisterEvent user) {
        return userService.saveUser(user);
    }

    @PutMapping
    public ResponseEntity<ApiResponse> updateUser(@RequestBody UpdateUserRequest updateData) {
        return userService.updateUser(updateData);
    }

    @DeleteMapping
    public ResponseEntity<ApiResponse> deleteUser(@RequestBody UUID id) {
        return userService.deleteUser(id);
    }

    
}
