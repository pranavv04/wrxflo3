package com.example.quizpoll.repos;

import com.example.quizpoll.dtos.PollDto;
import com.example.quizpoll.dtos.PollSummary;
import com.example.quizpoll.entities.Polls;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface PollRepository extends JpaRepository<Polls, Long> {
    List<PollSummary> findByCreatedBy_Id(Long id);

    List<PollSummary> findAllBy();

    List<Polls>findByQuestionContainingIgnoreCase(String keyword);
}