package com.example.quizpoll.dtos;

public interface  VoteSummary {
  Long getId();
  Long getOptionId();
  String getPollId();
  Long getQuestionId();
  String getQuestionText();
  Long getUserId();
  String getUsername();

}
