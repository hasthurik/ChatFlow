package com.example.user_service.DTO.request;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class UserRegisterEvent {
    String username;
    String displayName;
    String bio;
    String password;
    String email;
    String phoneNumber;
}
