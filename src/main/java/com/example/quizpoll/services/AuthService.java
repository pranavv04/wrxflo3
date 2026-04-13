package com.example.quizpoll.services;

import com.example.quizpoll.dtos.*;
import com.example.quizpoll.entities.UserRole;
import com.example.quizpoll.entities.Users;
import com.example.quizpoll.exceptions.BadRequestException;
import com.example.quizpoll.exceptions.ResourceNotFoundException;
import com.example.quizpoll.repos.UserRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@Service
public class AuthService {
    private final JwtService jwtService;
    private final UserRepository userRepository;
    private final AuthenticationManager authenticationManager;
    private  final PasswordEncoder passwordEncoder;
    public AuthService(JwtService jwtService,UserRepository userRepository, AuthenticationManager authenticationManager, PasswordEncoder passwordEncoder){
        this.jwtService=jwtService;
        this.authenticationManager=authenticationManager;
        this.passwordEncoder=passwordEncoder;
        this.userRepository=userRepository;
    }

    public LoginResponseDto login(LoginDto loginDto) {
        if(loginDto.getName().trim().isEmpty()){
            throw new ResourceNotFoundException("name field is empty");
        }
        if(loginDto.getPassword().trim().isEmpty()){
            throw new ResourceNotFoundException("password is empty");
        }
        try {

            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginDto.getName(), loginDto.getPassword())
            );

            Users user = (Users) authentication.getPrincipal();
            LoginResponseDto loginResponseDto = new LoginResponseDto();
            String token = jwtService.generateToken(user);
            loginResponseDto.setName(user.getName());
            loginResponseDto.setRole(user.getRole());
            loginResponseDto.setExpriy(new Date(System.currentTimeMillis() + 3600000 * 8));
            loginResponseDto.setUserId(user.getId());
            loginResponseDto.setToken(token);
            return loginResponseDto;
        } catch (Exception e) {
            System.out.println(e);
            return null;

        }

    }

    public RegisterDto register(UserSignInDto dto){

        if(dto.getEmail()==null || dto.getEmail().trim().isEmpty()){
            throw new BadRequestException("email is empty");
        }
        if(dto.getName()==null ||dto.getName().trim().isEmpty()){
            throw new BadRequestException("name is empty");
        }
        if(dto.getRole()==null || (!dto.getRole().equals(UserRole.USER)  && !dto.getRole().equals(UserRole.ADMIN))){
            throw new BadRequestException("Role is empty");
        }

        Users existingUser = userRepository.findByEmail(dto.getEmail()).orElse(null);
        if(existingUser!=null){
            throw new IllegalArgumentException("User exists already");
        }
        Users newUser = new Users();
        newUser.setName(dto.getName());
        newUser.setEmail(dto.getEmail());
        newUser.setRole(dto.getRole());
        newUser.setDate(LocalDate.now());
        newUser.setPassword(passwordEncoder.encode(dto.getPassword()));
        RegisterDto registerDto = new RegisterDto();

        registerDto.setDate(newUser.getDate());
        registerDto.setEmail(newUser.getEmail());
        registerDto.setRole(newUser.getRole());
        registerDto.setName(newUser.getName());

        userRepository.save(newUser);
        return registerDto;
    }



}
