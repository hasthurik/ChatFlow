package com.example.user_service.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class UserSettings {

    @Id
    private Long id;

    private String publicId;

    private boolean darkMode = false;


}
