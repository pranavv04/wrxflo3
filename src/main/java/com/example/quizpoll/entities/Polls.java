package com.example.quizpoll.entities;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import org.antlr.v4.runtime.misc.NotNull;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "quiz_polls")
public class Polls {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "poll_id")
    private Long id;
    @ManyToOne
    @JoinColumn(name = "user_id")
    private Users createdBy;
    @Column(nullable = false)
    private String question;
    @Enumerated(EnumType.STRING)
    private PollStatus status;
    @Column(name = "created_at")
    private LocalDate date;
    @OneToMany(mappedBy = "poll", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<PollOption>options;

    public List<PollOption> getOptions() {
        return options;
    }

    public void setOptions(List<PollOption> options) {
        this.options = options;
    }

    public Users getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(Users createdBy) {
        this.createdBy = createdBy;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Users getCreated_by() {
        return createdBy;
    }

    public void setCreated_by(Users created_by) {
        this.createdBy = created_by;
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

    public Polls(Long id, LocalDate date, PollStatus status, String question, Users createdBy) {
        this.id = id;
        this.date = date;
        this.status = status;
        this.question = question;
        this.createdBy = createdBy;
    }

    public Polls(){

    }

    public LocalDate g4() {
        return null;
    }
}
