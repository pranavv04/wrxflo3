package com.example.quizpoll.services;

import com.example.quizpoll.dtos.UserAdminDto;
import com.example.quizpoll.entities.UserRole;
import com.example.quizpoll.entities.Users;
import com.example.quizpoll.exceptions.BadRequestException;
import com.example.quizpoll.exceptions.ResourceNotFoundException;
import com.example.quizpoll.repos.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public List<UserAdminDto> getAllUsers(){
        return userRepository.findAll()
                .stream()
                .map(user -> new UserAdminDto(
                        user.getId(),
                        user.getName(),
                        user.getEmail(),
                        user.getRole()
                )).toList();
//        return users;
    }

    public UserAdminDto getSingleUser(Long userId){
        Users user = userRepository.findById(userId).orElseThrow(()-> new ResourceNotFoundException("User does not exists"));
        UserAdminDto userDto = new UserAdminDto();
        userDto.setId(user.getId());
        userDto.setEmail(user.getEmail());
        userDto.setName(user.getName());
        userDto.setRole(user.getRole());
        return userDto;
    }

    public String deleteUser(Long userId){
         Users user = userRepository.findById(userId).orElseThrow(()->new ResourceNotFoundException("User doesnt exists"));
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if(auth == null){
            throw new ResourceNotFoundException("auth is null");
        }
        String username = auth.getName();

        Users externalUser = userRepository.findByName(username).orElseThrow(()->new ResourceNotFoundException("user doesnt exists"));
        if(externalUser.getRole()!= UserRole.ADMIN){
            throw new BadRequestException("Only admins are allowed to delete");
        }
         userRepository.delete(user);
         return "User deleted";
    }
}
