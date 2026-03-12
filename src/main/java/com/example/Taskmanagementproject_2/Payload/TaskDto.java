package com.example.Taskmanagementproject_2.Payload;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class TaskDto {
    private long taskid;
    private String taskname;
}
