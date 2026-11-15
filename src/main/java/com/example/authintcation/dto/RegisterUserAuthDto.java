package com.example.authintcation.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;

@Getter
public class RegisterUserAuthDto {
    
    @NotBlank(message = "name is required")
    
    @Size(min=2, max = 50)  
    private String userName;
    
    @NotBlank (message = "email is required")
    private String userEmail;

    @NotNull(message = "phone no is required")
    @Min(value = 1_000_000_000L, message = "phone no must contain 10 digits")
    @Max(value = 9_999_999_999L, message = "phone no must contain 10 digits")
    private Long userPhone;

    @NotBlank (message = "password is required")
    @Size (min = 8, max=15)
    private String userPassword;
}
