package com.example.quizpoll.controllers;

import com.example.quizpoll.dtos.CreateOptionDto;
import com.example.quizpoll.dtos.OptionDto;
import com.example.quizpoll.dtos.PollOptionSummary;
import com.example.quizpoll.entities.PollOption;
import com.example.quizpoll.services.PollOptionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/options")
public class PollOptionController {

    private final PollOptionService optionService;
    public PollOptionController(PollOptionService optionService){
        this.optionService = optionService;
    }
    @PostMapping("/create")
    public ResponseEntity<OptionDto>createOption(@RequestBody CreateOptionDto options){
        return ResponseEntity.ok(optionService.createOption(options));
    }
    @GetMapping("/showoptions/{pollid}")
    public ResponseEntity<List<PollOptionSummary>> findOptionsById(@PathVariable Long pollid){
        return ResponseEntity.ok(optionService.findByPollId(pollid));
    }
    @DeleteMapping("/deleteoption/{optionId}")
    public ResponseEntity<String>deleteOption(@PathVariable Long optionId){
        return ResponseEntity.ok(optionService.deleteOption(optionId));
    }
}
