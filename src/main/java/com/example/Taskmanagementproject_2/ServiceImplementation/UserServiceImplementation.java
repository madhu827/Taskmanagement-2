package com.example.Taskmanagementproject_2.ServiceImplementation;

import com.example.Taskmanagementproject_2.Entity.User;
import com.example.Taskmanagementproject_2.Payload.UserDto;
import com.example.Taskmanagementproject_2.Repository.UserRepository;
import com.example.Taskmanagementproject_2.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImplementation implements UserService {
    @Autowired
    private UserRepository userRepo;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Override
    public UserDto registerUser(UserDto userdto) {
      userdto.setPassword(passwordEncoder.encode(userdto.getPassword()));
       User user= UserDtoToEntity(userdto);
        userRepo.save(user);

        return EntityToUserDto(user);
    }
    private User UserDtoToEntity(UserDto userdto){
        User user=new User();
        user.setName(userdto.getName());
        user.setPassword(userdto.getPassword());
        user.setEmail(userdto.getEmail());
        return user;
    }
    private UserDto EntityToUserDto(User user){
        UserDto userdto=new UserDto();
        userdto.setName(user.getName());
        userdto.setPassword(user.getPassword());
        userdto.setEmail(user.getEmail());
        userdto.setUserid(user.getUserid());
        return userdto;
    }
}
