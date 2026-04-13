package com.example.quizpoll.dtos;

public class CreateOptionDto {
    private String optionText;
    private OptionPollDto pollId;

    public String getOptionText() {
        return optionText;
    }

    public void setOptionText(String optionText) {
        this.optionText = optionText;
    }

    public OptionPollDto getPollId() {
        return pollId;
    }

    public void setPollId(OptionPollDto pollId) {
        this.pollId = pollId;
    }
}
