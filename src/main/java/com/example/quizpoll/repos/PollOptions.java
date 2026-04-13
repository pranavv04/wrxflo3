package com.example.quizpoll.repos;

import com.example.quizpoll.dtos.PollOptionSummary;
import com.example.quizpoll.entities.PollOption;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface PollOptions extends JpaRepository<PollOption, Long> {

    List<PollOptionSummary> findByPoll_Id(Long pollId);

}