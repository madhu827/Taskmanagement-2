package com.example.Taskmanagementproject_2.Repository;

import com.example.Taskmanagementproject_2.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {


   Optional<User> findByEmail(String email);
}
