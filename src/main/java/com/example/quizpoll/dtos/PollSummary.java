package com.example.quizpoll.dtos;

import com.example.quizpoll.entities.PollStatus;

public interface PollSummary {
    Long getId();
    String getQuestion();
    PollStatus getStatus();
    UserSummaryDto getCreatedBy();
}