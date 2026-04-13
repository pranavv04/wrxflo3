package com.example.quizpoll.dtos;

import com.example.quizpoll.entities.PollOption;
import com.example.quizpoll.entities.Polls;
import com.example.quizpoll.entities.Users;

public class VoteRequestDto {
    private Long pollId;
    private Long userId;
    private Long optionId;

    public Long getPollId() {
        return pollId;
    }

    public void setPollId(Long pollId) {
        this.pollId = pollId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getOptionId() {
        return optionId;
    }

    public void setOptionId(Long optionId) {
        this.optionId = optionId;
    }
}
