package com.example.Taskmanagementproject_2.Service;

import com.example.Taskmanagementproject_2.Payload.TaskDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface TaskService {

    TaskDto saveTask(long userid, TaskDto taskdto);

    public List<TaskDto> getalltasks(long userid);

     public TaskDto gettasksById(long userid, long taskid);

     public  void deletetask(long userid, long taskid);
}
