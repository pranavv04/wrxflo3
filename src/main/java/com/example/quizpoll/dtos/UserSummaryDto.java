package com.example.quizpoll.dtos;

import com.example.quizpoll.entities.UserRole;

public interface UserSummaryDto {
    Long getId();
    String getName();
    String getEmail();
    String getRole();
}