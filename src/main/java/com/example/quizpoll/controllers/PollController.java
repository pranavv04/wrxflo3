package com.example.quizpoll.controllers;

import com.example.quizpoll.dtos.*;
import com.example.quizpoll.entities.Polls;
import com.example.quizpoll.repos.PollRepository;
import com.example.quizpoll.services.PollService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/polls")
public class PollController {

    private final PollService pollService;

    public PollController(PollService pollService){
        this.pollService = pollService;

    }

    @PostMapping("/create")
    public ResponseEntity<PollDto> createPoll(@RequestBody PollCreateDto polls){

        return ResponseEntity.ok(pollService.createPoll(polls));
    }

    @GetMapping("/allpolls")
    public ResponseEntity<List<PollSummary>>getAllpolls(){
        return ResponseEntity.ok(pollService.getAllPolls());
    }
    @GetMapping("/singlepoll/{pollid}")
    public ResponseEntity<SinglePollDto> getSinglePoll(@PathVariable  Long pollid){
        return ResponseEntity.ok(pollService.getSinglePoll(pollid));
    }
    @DeleteMapping("/delete/{pollId}")
    public ResponseEntity<String>deletePoll(@PathVariable Long pollId){
        return ResponseEntity.ok(pollService.deletePoll(pollId));
    }
    @GetMapping("/userpolls/{userid}")
    public ResponseEntity<List<PollSummary>>findByUserId(@PathVariable  Long userid){
        return ResponseEntity.ok(pollService.findByUserId(userid));
    }
    @PutMapping("/updatepoll")
    public ResponseEntity<String>updatePoll(@RequestBody Polls poll){
        return ResponseEntity.ok(pollService.updatePoll(poll));
    }

    @GetMapping("/search")
    public ResponseEntity<List<PollDto>>search(@RequestParam String keyword){
        return ResponseEntity.ok(pollService.search(keyword));
    }


}
