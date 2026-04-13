package com.example.quizpoll.services;


import com.example.quizpoll.dtos.VoteRequestDto;
import com.example.quizpoll.entities.*;
import com.example.quizpoll.exceptions.BadRequestException;
import com.example.quizpoll.exceptions.ResourceNotFoundException;
import com.example.quizpoll.repos.PollRepository;
import com.example.quizpoll.repos.VotesRepository;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class VoteService {
    private final VotesRepository votesRepository;
    private final PollRepository pollRepository;

    public VoteService(VotesRepository votesRepository, PollRepository pollRepository){
        this.votesRepository = votesRepository;
        this.pollRepository = pollRepository;
    }

    public String createVote(VoteRequestDto voteRequestDto){

      if(voteRequestDto.getOptionId() == null){
          throw new ResourceNotFoundException("option id is null");
      }
      if(voteRequestDto.getPollId() == null){
          throw new ResourceNotFoundException("poll id is null");
      }
      if(voteRequestDto.getUserId() == null){
          throw new ResourceNotFoundException("user id is null");
      }
      Votes votes = new Votes();
        Polls poll = new Polls();
     poll.setId(voteRequestDto.getPollId());
        Users user = new Users();
        user.setId(voteRequestDto.getUserId());
        PollOption option = new PollOption();
        option.setId(voteRequestDto.getOptionId());
        Polls newpolls = pollRepository.findById(poll.getId()).orElseThrow();
        if(newpolls.getStatus()== PollStatus.CLOSED){
            throw new BadRequestException("This Poll is closed you cant vote!!");
        }
      votes.setUser_id(user);
      votes.setPoll_id(poll);
      votes.setOption_id(option);
       votesRepository.save(votes);
       return "voting done";
    }

    public Long countVotes(Long pollId){
       return votesRepository.countByPoll_Id( pollId);
    }

    public Long countOptionVotes(Long optionId){
       return votesRepository.countByOption_Id(optionId);
    }

    public List<Votes>getVotesByUser(Long userId){
        return votesRepository.findByUser_Id(userId);

    }

    public String deleteByOptionId(Long optionId){
    List<Votes> vote =  votesRepository.findByOption_Id(optionId);
        for(var v : vote){
            votesRepository.deleteById(v.getId());
        }
      return "VOTE DELETED";
    }


    public String deleteByPollId(Long pollId){
        List<Votes> vote=  votesRepository.findByPoll_Id(pollId);
        for(var v : vote){
            votesRepository.deleteById(v.getId());
        }

        return "VOTE DELETED";

    }


}
