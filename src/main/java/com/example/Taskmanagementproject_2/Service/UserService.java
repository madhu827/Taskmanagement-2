package com.example.Taskmanagementproject_2.Service;

import com.example.Taskmanagementproject_2.Payload.UserDto;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;

@Service
public interface UserService {


 public   UserDto registerUser(UserDto userdto);
}
