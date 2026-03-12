package com.example.Taskmanagementproject_2.ServiceImplementation;

import com.example.Taskmanagementproject_2.Entity.Task;
import com.example.Taskmanagementproject_2.Entity.User;
import com.example.Taskmanagementproject_2.Exception.ApiException;
import com.example.Taskmanagementproject_2.Exception.TaskNotFoundException;
import com.example.Taskmanagementproject_2.Exception.UserNotFoundException;
import com.example.Taskmanagementproject_2.Payload.TaskDto;
import com.example.Taskmanagementproject_2.Repository.TaskRepository;
import com.example.Taskmanagementproject_2.Repository.UserRepository;
import com.example.Taskmanagementproject_2.Service.TaskService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
public class TaskServiceImplementation implements TaskService {
    @Autowired
    private TaskRepository taskRepo;
    @Autowired
    private ModelMapper modelmapper;
    @Autowired
    private UserRepository userRepo;
    @Override
    public TaskDto saveTask(long userid, TaskDto taskdto) {
        User user =userRepo.findById(userid).orElseThrow(
                ()->new UserNotFoundException(String.format("User Id %d is not found",userid))
        );
        Task task = modelmapper.map(taskdto, Task.class);
        task.setUser(user);
        Task savedtask=taskRepo.save(task);
        return modelmapper.map(savedtask,TaskDto.class);
    }

    @Override
    public List<TaskDto> getalltasks(long userid) {
        User user =userRepo.findById(userid).orElseThrow(
                ()->new UserNotFoundException(String.format("User Id %d is not found",userid))
        );
         List<Task> tasks=taskRepo.findAllByUserUserid(userid);

        return tasks.stream().map(
                task->modelmapper.map(task,TaskDto.class)
        ).collect(Collectors.toList());
    }

    @Override
    public TaskDto gettasksById(long userid, long taskid) {
        User user=userRepo.findById(userid).orElseThrow(
                ()->new UserNotFoundException(String.format("user Id %d is not found",userid))
        );
        Task task=taskRepo.findById(taskid).orElseThrow(
                ()->new TaskNotFoundException(String.format("task Id %d is not found",taskid))
        );
        if(user.getUserid()!= task.getUser().getUserid()){
            throw  new ApiException(String.format("task ID %d is not belong to the user ID %d",taskid,userid));
        }

        return modelmapper.map(task,TaskDto.class);
    }

    @Override
    public void deletetask(long userid, long taskid) {
        User user=userRepo.findById(userid).orElseThrow(
                ()->new UserNotFoundException(String.format("user Id %d is not found",userid))
        );
        Task task=taskRepo.findById(taskid).orElseThrow(
                ()->new TaskNotFoundException(String.format("task Id %d is not found",taskid))
        );
        if(user.getUserid()!= task.getUser().getUserid()){
            throw  new ApiException(String.format("task ID %d is not belong to the user ID %d",taskid,userid));
        }
        taskRepo.deleteById(taskid);
    }

}
