package com.example.user_service.enums;

public enum UserStatus {
    ACTIVE("АКТИВНЫЙ"),
    INACTIVE("ВРЕМЕННО НЕАКТИВНЫЙ"),
    SUSPENDED("ЗАБЛОКИРОВАН АДМИНИСТРАЦИЕЙ"),
    PENDING("не подтвердил email");

    UserStatus(String s) {
    }
}
