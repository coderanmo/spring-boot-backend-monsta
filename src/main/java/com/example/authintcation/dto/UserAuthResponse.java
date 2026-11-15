package com.example.authintcation.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter 
@Setter 
@AllArgsConstructor 
@NoArgsConstructor 
@Builder 
public class UserAuthResponse {
    private Long id;
    private String userName;
    private String userEmail;
    private String message;
}
