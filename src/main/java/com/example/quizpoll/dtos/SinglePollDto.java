package com.example.quizpoll.dtos;

import com.example.quizpoll.entities.PollStatus;
import org.springframework.security.core.userdetails.User;

import java.time.LocalDate;
import java.util.List;

public class SinglePollDto {
    private Long id;
    private String question;
    private PollStatus status;
    private LocalDate date;
    private List<PollOptionSummary> options;
    private UserDto userDto;

    public UserDto getUserDto() {
        return userDto;
    }

    public void setUserDto(UserDto userDto) {
        this.userDto = userDto;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public PollStatus getStatus() {
        return status;
    }

    public void setStatus(PollStatus status) {
        this.status = status;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public List<PollOptionSummary> getOptions() {
        return options;
    }

    public void setOptions(List<PollOptionSummary> options) {
        this.options = options;
    }

    public SinglePollDto(Long id, String question, PollStatus status, LocalDate date) {
        this.id = id;
        this.question = question;
        this.status = status;
        this.date = date;
//        this.userSummaryDto = userSummaryDto;
    }
}
