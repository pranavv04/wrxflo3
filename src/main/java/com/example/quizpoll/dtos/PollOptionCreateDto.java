package com.example.quizpoll.dtos;

import com.example.quizpoll.entities.Polls;

public class PollOptionCreateDto {
    private Polls poll;
    private String optionText;



    public Polls getPoll() {
        return poll;
    }

    public void setPoll(Polls poll) {
        this.poll = poll;
    }

    public String getOptionText() {
        return optionText;
    }

    public void setOptionText(String optionText) {
        this.optionText = optionText;
    }
}
