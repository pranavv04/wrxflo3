package com.example.quizpoll.entities;

import jakarta.persistence.*;
import org.apache.catalina.User;

@Entity
@Table(
        name = "votes",
        uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "poll_id"})
)
public class Votes {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "poll_id")
    private Polls poll;
    @ManyToOne
    @JoinColumn(name = "option_id")
    private PollOption option;
    @ManyToOne
    @JoinColumn(name = "user_id")
    private Users user;

    public Polls getPoll_id() {
        return poll;
    }

    public void setPoll_id(Polls poll) {
        this.poll = poll;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Users getUser_id() {
        return user;
    }

    public void setUser_id(Users user) {
        this.user = user;
    }

    public PollOption getOption_id() {
        return option;
    }

    public void setOption_id(PollOption option) {
        this.option = option;
    }

    public Votes(Long id, PollOption option_id, Users user_id, Polls poll_id) {
        this.id = id;
        this.option = option_id;
        this.user = user_id;
        this.poll = poll_id;
    }

    public Votes(){}
}
