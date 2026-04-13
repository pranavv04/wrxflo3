package com.example.quizpoll.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name = "poll_options")
public class PollOption {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "poll_id", referencedColumnName = "poll_id")
    @JsonBackReference
    private Polls poll;
    @Column(name = "option_text", nullable = false)
    private String optionText;




    public Polls getPollId() {
        return poll;
    }

    public void setPollId(Polls pollId) {
        this.poll = pollId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOptionText() {
        return optionText;
    }

    public void setOptionText(String optionText) {
        this.optionText = optionText;
    }

    public PollOption(Long id, String optionText, Polls pollId) {
        this.id = id;
        this.optionText = optionText;
        this.poll = pollId;
    }

    public PollOption(){}
}
