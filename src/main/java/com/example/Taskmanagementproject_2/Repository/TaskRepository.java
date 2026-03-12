package com.example.Taskmanagementproject_2.Repository;

import com.example.Taskmanagementproject_2.Entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task,Long> {


    List<Task> findAllByUserUserid(long userid);
}
