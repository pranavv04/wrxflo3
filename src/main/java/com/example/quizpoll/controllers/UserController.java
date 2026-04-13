package com.example.quizpoll.controllers;

import com.example.quizpoll.dtos.*;
import com.example.quizpoll.entities.Users;
import com.example.quizpoll.services.AuthService;

import com.example.quizpoll.services.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auth")
public class UserController {
    private final UserService userService;
    private final AuthService authService;
    public UserController(AuthService authService, UserService userService){
        this.authService = authService;
        this.userService=userService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@RequestBody LoginDto loginDto){

        return ResponseEntity.ok(authService.login(loginDto));
    }

    @PostMapping("/register")
    public ResponseEntity<RegisterDto> register(@RequestBody UserSignInDto user){
        return ResponseEntity.ok(authService.register(user));
    }

    @GetMapping("/allusers")
    public ResponseEntity<List<UserAdminDto>> getAll(){
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/singleuser/{userid}")
    public ResponseEntity<UserAdminDto> getSingleUser(@PathVariable Long userid){
        return ResponseEntity.ok(userService.getSingleUser(userid));
    }

    @DeleteMapping("/deleteuser/{userid}")
    public ResponseEntity<String>deleteUser(@PathVariable Long userid){
        return ResponseEntity.ok(userService.deleteUser(userid));
    }
}
