package com.example.quizpoll.dtos;

import com.example.quizpoll.entities.PollStatus;
import com.example.quizpoll.entities.Users;

public class PollCreateDto {
    private Long id;
    private Users createdBy;
    private String question;
    private PollStatus status;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Users getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(Users createdBy) {
        this.createdBy = createdBy;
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
}
