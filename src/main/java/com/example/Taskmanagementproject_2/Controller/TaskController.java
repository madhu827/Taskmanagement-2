package com.example.Taskmanagementproject_2.Controller;
import com.example.Taskmanagementproject_2.Payload.TaskDto;
import com.example.Taskmanagementproject_2.Service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class TaskController {
    @Autowired
    public TaskService taskservice;
    @PostMapping("/{userid}/tasks")
    public ResponseEntity<TaskDto> saveTask(@PathVariable(name="userid") long userid, @RequestBody TaskDto taskdto){
        return new ResponseEntity<>(taskservice.saveTask(userid,taskdto), HttpStatus.CREATED);
    }
    @GetMapping("/{userid}/tasks")
  public ResponseEntity<List<TaskDto>> getalltasks(@PathVariable(name="userid") long userid){
        return new ResponseEntity<>(taskservice.getalltasks(userid),HttpStatus.OK);
  }
  @GetMapping("/{userid}/tasks/{taskid}")
  public ResponseEntity<TaskDto> gettasksById(@PathVariable(name="userid") long userid,@PathVariable(name="taskid") long taskid){
        return new ResponseEntity<>(taskservice.gettasksById(userid,taskid),HttpStatus.OK);

  }
  @DeleteMapping("/{userid}/tasks/{taskid}")
  public ResponseEntity<String> deletetask(@PathVariable(name="userid") long userid,@PathVariable(name="taskid") long taskid){
        taskservice.deletetask(userid,taskid);
        return new ResponseEntity<>("task is deleted successfully",HttpStatus.OK);

  }


}
