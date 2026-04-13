package com.example.quizpoll.controllers;

import com.example.quizpoll.dtos.VoteRequestDto;
import com.example.quizpoll.entities.Votes;
import com.example.quizpoll.services.VoteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/votes")
public class VoteController {

    private final VoteService voteService;

    public VoteController(VoteService voteService){
        this.voteService=voteService;
    }
    @PostMapping("/create")
    public ResponseEntity<String>createVote(@RequestBody VoteRequestDto requestDto){
        return ResponseEntity.ok(voteService.createVote(requestDto));
    }//check on this one
    @GetMapping("/countvotes/{pollId}")
    public ResponseEntity<Long>countVotes(@PathVariable Long pollId){
        return ResponseEntity.ok(voteService.countVotes(pollId));
    }//bug
    @GetMapping("/countoptionvotes/{optionId}")
    public ResponseEntity<Long> countOptionVotes(@PathVariable Long optionId){
        return ResponseEntity.ok(voteService.countOptionVotes(optionId));
    }//bug
    @GetMapping("/uservotes/{userId}")
    public ResponseEntity<List<Votes>>getVotesByUser(@PathVariable Long userId){
        return ResponseEntity.ok(voteService.getVotesByUser(userId));
    } //bug


}
