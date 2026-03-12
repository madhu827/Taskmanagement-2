package com.example.Taskmanagementproject_2.Payload;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class JwtAuthResponse {
    private String token;
    private String tokenType="Bearer";

    public JwtAuthResponse(String token){
        this.token=token;
    }
}
