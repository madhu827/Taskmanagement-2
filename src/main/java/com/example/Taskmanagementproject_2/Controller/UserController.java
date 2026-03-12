package com.example.Taskmanagementproject_2.Controller;
import com.example.Taskmanagementproject_2.Payload.JwtAuthResponse;
import com.example.Taskmanagementproject_2.Payload.LoginDto;
import com.example.Taskmanagementproject_2.Payload.UserDto;

import com.example.Taskmanagementproject_2.Security.JwtTokenProvider;
import com.example.Taskmanagementproject_2.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    @Autowired
    private UserService userservice;
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @PostMapping("/api/auth/register")
    public ResponseEntity<UserDto> registerUser(@RequestBody UserDto userdto){
        return new ResponseEntity<>(userservice.registerUser(userdto), HttpStatus.CREATED);
    }
    @PostMapping("/api/auth/login")
    public ResponseEntity<JwtAuthResponse> loginUser(@RequestBody  LoginDto logindto){
        Authentication authentication=
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(logindto.getEmail(),logindto.getPassword())
                );
        System.out.println(authentication);
        SecurityContextHolder.getContext().setAuthentication(authentication);
        String token=jwtTokenProvider.generateToken(authentication);
        return ResponseEntity.ok(new JwtAuthResponse(token));


    }

}
