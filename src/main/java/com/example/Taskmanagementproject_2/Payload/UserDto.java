package com.example.Taskmanagementproject_2.Payload;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class UserDto {
    private  long userid;
    private String name;
    private String password;
    private String email;
}
