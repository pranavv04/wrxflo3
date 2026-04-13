package com.example.quizpoll.services;


import com.example.quizpoll.configs.SecurityConfig;
import com.example.quizpoll.dtos.*;
import com.example.quizpoll.entities.Polls;
import com.example.quizpoll.entities.UserRole;
import com.example.quizpoll.entities.Users;
import com.example.quizpoll.exceptions.BadRequestException;
import com.example.quizpoll.exceptions.ResourceNotFoundException;
import com.example.quizpoll.repos.PollOptions;
import com.example.quizpoll.repos.PollRepository;
import com.example.quizpoll.repos.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PollService {
    private final PollRepository pollRepository;
    private final PollOptions pollOptions;
    private final VoteService voteService;
    private final UserRepository userRepository;
    public PollService(PollRepository pollRepository, PollOptions pollOptions, VoteService voteService,UserRepository userRepository){
        this.pollRepository = pollRepository;
        this.pollOptions = pollOptions;
        this.voteService = voteService;
        this.userRepository = userRepository;
    }

    public PollDto createPoll(PollCreateDto pollsdto){
        if(pollsdto.getQuestion().trim().isEmpty()){
            throw new ResourceNotFoundException("question is empty");
        }
        if(pollsdto.getStatus() == null){
            throw new BadRequestException("status is empty");
        }
       Polls polls = new Polls();

        polls.setDate(LocalDate.now());
        polls.setQuestion(pollsdto.getQuestion());
        polls.setCreatedBy(pollsdto.getCreatedBy());
        polls.setId(pollsdto.getId());
        polls.setStatus(pollsdto.getStatus());

        Polls savedPoll = pollRepository.save(polls);
        PollDto dto = new PollDto();
        dto.setId(savedPoll.getId());
        UserDto userDto = new UserDto();
        Users user = userRepository.findById(polls.getCreated_by().getId()).orElseThrow();
        userDto.setId(user.getId());
        userDto.setName(user.getName());
        userDto.setEmail(user.getEmail());
        dto.setCreated_by(userDto);
        dto.setDate(savedPoll.getDate());
        dto.setQuestion(savedPoll.getQuestion());
        dto.setStatus(savedPoll.getStatus());

        return dto;
    }

    public List<PollSummary>getAllPolls(){
        return pollRepository.findAllBy();
    }

    public SinglePollDto getSinglePoll(Long pollId){

       Polls poll = pollRepository.findById(pollId).orElseThrow(()-> new ResourceNotFoundException("Poll not found"));
       List<PollOptionSummary>options = pollOptions.findByPoll_Id(pollId);

        SinglePollDto dto = new SinglePollDto(

                poll.getId(),
                poll.getQuestion(),
                poll.getStatus(),
                poll.getDate()
        );

        Users user = poll.getCreated_by();
        UserDto userDto = new UserDto();
        userDto.setId(user.getId());
        userDto.setEmail(user.getEmail());
        userDto.setName(user.getName());
        dto.setOptions(options);
        dto.setUserDto(userDto);
        return dto;
    }

    public String deletePoll(Long pollId){
        Polls poll = pollRepository.findById(pollId).orElseThrow(()-> new RuntimeException("poll id not found"));
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        Users externalUser = userRepository.findByName(username).orElseThrow(()->new RuntimeException("user not found"));
        Users owner = poll.getCreated_by();
        if(externalUser.getRole() != UserRole.ADMIN && !owner.getId().equals(externalUser.getId())){
            throw  new BadRequestException("You are not allowed to delete the poll");

        }

        voteService.deleteByPollId(pollId);
         pollRepository.deleteById(pollId);
         return "Poll question deleted";
    }

    public List<PollSummary>findByUserId(Long userId){
        return pollRepository.findByCreatedBy_Id(userId);
    }

    public String updatePoll(Polls newpoll){
        Optional<Polls> optionalpoll = pollRepository.findById(newpoll.getId());
        if(optionalpoll.isEmpty()){
            throw new ResourceNotFoundException("Poll does not exists");
        }
        Polls poll = optionalpoll.get();
        poll.setDate(LocalDate.now());
        poll.setStatus(newpoll.getStatus());
        poll.setQuestion(newpoll.getQuestion());
        pollRepository.save(poll);
        return "Update successful";
    }

    public List<PollDto> search(String keyword){

        return new ArrayList<>(pollRepository.findByQuestionContainingIgnoreCase(keyword).stream().map(p -> new PollDto(p.getId(),p.getQuestion(),p.getStatus(),p.getDate())).collect(Collectors.toList()));
    }




}
