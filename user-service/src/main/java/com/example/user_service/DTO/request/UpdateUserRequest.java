package com.example.user_service.DTO.request;

import lombok.Getter;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.UUID;

@Getter
public class UpdateUserRequest {
    private UUID publicId;
    private String username;
    private String bio;
    private String displayName;
    private String email;
    private String phoneNumber;
}
