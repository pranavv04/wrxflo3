package com.example.quizpoll.dtos;

import com.example.quizpoll.entities.Polls;

public class OptionDto {
    private PollDto pollId;
    private String optionText;

    public PollDto getPollId() {
        return pollId;
    }

    public void setPollId(PollDto pollId) {
        this.pollId = pollId;
    }

    public String getOptionText() {
        return optionText;
    }

    public void setOptionText(String optionText) {
        this.optionText = optionText;
    }
}
