package com.example.quizpoll.repos;

import com.example.quizpoll.entities.PollOption;
import com.example.quizpoll.entities.Polls;
import com.example.quizpoll.entities.Users;
import com.example.quizpoll.entities.Votes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface VotesRepository extends JpaRepository<Votes, Long> {
    List<Votes> findByPoll_Id(Long id);
    List<Votes> findByOption_Id(Long id);
    List<Votes> findByUser_Id(Long id);
    long countByOption_Id(Long optionId);
    long countByPoll_Id(Long pollId);
}
