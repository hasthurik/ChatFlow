package com.example.user_service.service;

import com.example.user_service.DTO.request.UpdateUserRequest;
import com.example.user_service.DTO.request.UserRegisterEvent;
import com.example.user_service.DTO.response.ApiResponse;
import com.example.user_service.enums.UserStatus;
import com.example.user_service.entity.User;
import com.example.user_service.repository.UserRepo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Slf4j
@Service
public class UserService {

    private final UserRepo userRepo;

    public UserService(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = userRepo.findAll();
        if (users.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        else return new ResponseEntity<>(users, HttpStatus.OK);
    }

    public ResponseEntity<ApiResponse> saveUser(UserRegisterEvent user) {

        if (userRepo.existsByEmail(user.getEmail())) {
            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body(ApiResponse.builder()
                            .success(false)
                            .message("EMAIL ALREADY EXISTS")
                            .errorCode("409")
                            .build());
        }

        User savedUser = new User();
        savedUser.setEmail(user.getEmail());
        savedUser.setPhoneNumber(user.getPhoneNumber());
        savedUser.setPassword(user.getPassword());
        savedUser.setUsername(user.getUsername());
        savedUser.setDisplayName(user.getDisplayName());
        savedUser.setBio(user.getBio());
        savedUser.setStatus(UserStatus.ACTIVE);

        userRepo.save(savedUser);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.builder()
                        .success(true)
                        .message("Пользователь успешно создан")
                        .data(savedUser)
                        .build());
    }

    @Transactional
    public ResponseEntity<ApiResponse> updateUser(UpdateUserRequest updateData) {

        Optional<User> userOptional = userRepo.findByPublicId(updateData.getPublicId());

        if (userOptional.isEmpty()) {

            log.info("Пользователь c id: {} не найден", updateData.getPublicId());

            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.builder()
                            .success(false)
                            .message("пользователь не найден")
                            .build());
        }

        User user = userOptional.get();

        if (updateData.getBio() != null) {
            user.setBio(updateData.getBio());
        }
        if (updateData.getDisplayName() != null) {
            user.setDisplayName(updateData.getDisplayName());
        }
        if (updateData.getEmail() != null) {
            user.setEmail(updateData.getEmail());
        }
        if (updateData.getPhoneNumber() != null) {
            user.setPhoneNumber(updateData.getPhoneNumber());
        }
        if (updateData.getUsername() != null) {
            user.setUsername(updateData.getUsername());
        }


        log.info("данные пользователя c id: {} обновлены", updateData.getPublicId());

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.builder()
                        .success(true)
                        .message("Данные пользователя обновлены")
                        .data(updateData)
                        .build());
    }

    public ResponseEntity<ApiResponse> deleteUser(UUID id) {

        if (userRepo.findByPublicId(id).isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NO_CONTENT)
                    .body(ApiResponse.builder()
                            .success(false)
                            .message("пользователь не найден")
                            .data(id)
                            .build());
        }
        userRepo.deleteByPublicId(id);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.builder()
                        .success(true)
                        .message("пользователь удален")
                        .data(id)
                        .build());
    }
}
