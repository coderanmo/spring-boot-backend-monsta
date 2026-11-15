package com.example.authintcation.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ColorDto {

    private Long id;

    @NotBlank(message = "Color name is required")
    @Size(min = 2, max = 20,message = "Color name must be between 2 and 20 characters")
    private String colorName;
    

    @NotBlank(message = "color code is required") 
    private String colorCode;
    
    @NotBlank (message = "Color order is required")
    @Positive (message = "Price must be greater than zero")
    private Integer colorOrder;

    @Builder.Default
    private boolean colorStatus = true;
}