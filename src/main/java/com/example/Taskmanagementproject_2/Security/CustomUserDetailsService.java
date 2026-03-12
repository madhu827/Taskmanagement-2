package com.example.Taskmanagementproject_2.Security;

import com.example.Taskmanagementproject_2.Entity.User;
import com.example.Taskmanagementproject_2.Exception.UserNotFoundException;
import com.example.Taskmanagementproject_2.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    @Autowired
    private UserRepository userRepo;
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user= userRepo.findByEmail(email).orElseThrow(
                ()->new UserNotFoundException(String.format("user with eamil %s is not found",email))
        );
        Set<String> roles=new HashSet<>();
        roles.add("ROLE_ADMIN");
        return new org.springframework.security.core.userdetails.User(user.getEmail(),user.getPassword(),userauthorities(roles));
    }
    private Collection<? extends GrantedAuthority> userauthorities(Set<String> roles){
        return roles.stream().map(
                role->new SimpleGrantedAuthority(role)
        ).collect(Collectors.toList());
    }
}
