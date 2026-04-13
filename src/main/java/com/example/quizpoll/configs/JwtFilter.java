package com.example.quizpoll.configs;

import com.example.quizpoll.entities.Users;
import com.example.quizpoll.repos.UserRepository;
import com.example.quizpoll.services.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtFilter extends OncePerRequestFilter {
    private final UserRepository userRepository;
    private final JwtService jwtService;

    public JwtFilter(UserRepository userRepository, JwtService jwtService){
        this.userRepository=userRepository;
        this.jwtService=jwtService;
    }
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        final String requestHeader = request.getHeader("Authorization");
        if(requestHeader==null || !requestHeader.startsWith("Bearer ")){
            filterChain.doFilter(request,response);
            return;
        }
        String token = requestHeader.split("Bearer ")[1];;
        if(token.isEmpty()){
            filterChain.doFilter(request,response);
            return;
        }
        String username = jwtService.getUserNameFromToken(token);
       try{
           if(username!=null){
               Users user = userRepository.findByName(username).orElseThrow();

               UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
               SecurityContextHolder.getContext().setAuthentication(authToken);

               System.out.println("Auth set success");
               System.out.println(authToken.getAuthorities());
               System.out.println("JWT FILTER HIT: " + request.getRequestURI());
           }
       }
       catch (Exception e){
           System.err.println("Invalid JWT token: " + e.getMessage());

       }
        filterChain.doFilter(request,response);


    }
}
