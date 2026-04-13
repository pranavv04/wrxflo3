package com.example.quizpoll.services;

import com.example.quizpoll.dtos.*;
import com.example.quizpoll.entities.PollOption;
import com.example.quizpoll.entities.Polls;
import com.example.quizpoll.entities.Users;
import com.example.quizpoll.exceptions.BadRequestException;
import com.example.quizpoll.exceptions.ResourceNotFoundException;
import com.example.quizpoll.repos.PollOptions;
import com.example.quizpoll.repos.PollRepository;
import com.example.quizpoll.repos.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PollOptionService {
    private final PollOptions optionRepository;
    private final PollRepository pollRepository;
    private final UserRepository userRepository;

    public PollOptionService(PollOptions optionRepository, PollRepository pollRepository, UserRepository userRepository){
        this.optionRepository = optionRepository;
        this.pollRepository = pollRepository;
        this.userRepository = userRepository;
    }


    public OptionDto createOption(CreateOptionDto optiondto){
        if(optiondto.getOptionText().trim().isEmpty()){
            throw new ResourceNotFoundException("option is empty");
        }

        PollOption options = new PollOption();
        options.setOptionText(optiondto.getOptionText());
        Polls poll = pollRepository.findById(optiondto.getPollId().getId()).orElseThrow(()-> new ResourceNotFoundException("poll does not exists"));
        options.setPollId(poll);
        optionRepository.save(options);

        OptionDto dto = new OptionDto();
        dto.setOptionText(options.getOptionText());
        PollDto pollDto = new PollDto();
        pollDto.setId(poll.getId());
        pollDto.setStatus(poll.getStatus());
        pollDto.setDate(poll.getDate());
        pollDto.setQuestion(poll.getQuestion());
        Users user = userRepository.findById(poll.getCreatedBy().getId()).orElseThrow();
        UserDto userdto = new UserDto();
        userdto.setEmail(user.getEmail());
        userdto.setId(user.getId());
        userdto.setName(user.getName());
        pollDto.setCreated_by(userdto);
        dto.setPollId(pollDto);
        return dto;
    }
    
    public List<PollOptionSummary>findByPollId(Long pollId){
      List<PollOptionSummary> listofoptions = optionRepository.findByPoll_Id(pollId);
      if(listofoptions.size() <= 1){
          throw new BadRequestException("Two or more than Two options are required");
      }
        return  listofoptions;
//        return options;
    }

    public String deleteOption(Long optionId){
         optionRepository.deleteById(optionId);
         return "Option deleted";
    }



}
