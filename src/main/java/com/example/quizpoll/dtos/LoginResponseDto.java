package com.example.quizpoll.dtos;

import com.example.quizpoll.entities.UserRole;

import java.time.LocalDate;
import java.util.Date;

public class LoginResponseDto {
    String token;
    String name;
    UserRole role;
    Date expriy;

    Long userId;

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public UserRole getRole() {
        return role;
    }

    public void setRole(UserRole role) {
        this.role = role;
    }

    public Date getExpriy() {
        return expriy;
    }

    public void setExpriy(Date expriy) {
        this.expriy = expriy;
    }
}
