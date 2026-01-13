package com.example.user_service.DTO.response;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class UserResponse {

    UUID id;
    String username;
    String displayName;
    String bio;
}
