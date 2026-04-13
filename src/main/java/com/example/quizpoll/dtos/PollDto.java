package com.example.quizpoll.dtos;

import com.example.quizpoll.entities.PollStatus;
import com.example.quizpoll.entities.Users;
import org.springframework.cglib.core.Local;

import java.time.LocalDate;
import java.util.Date;

public class PollDto {
    private Long id;
    private UserDto created_by;
    private String question;
    private PollStatus status;
    private LocalDate date;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public UserDto getCreated_by() {
        return created_by;
    }

    public void setCreated_by(UserDto created_by) {
        this.created_by = created_by;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public PollStatus getStatus() {
        return status;
    }

    public void setStatus(PollStatus status) {
        this.status = status;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public PollDto(Long id, String question, PollStatus status, LocalDate date){
        this.id = id;
        this.question = question;
        this.status = status;
        this.date = date;
    }
    public PollDto(){}
}
