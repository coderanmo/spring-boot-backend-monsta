package com.example.authintcation.dto.category;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter 
@Setter 
public class CategoryRequestDto {
    @NotBlank(message="category name is required")
    String categoryName;
    
    @NotBlank (message = "category image is required")
    String categoryImage;

    @NotNull(message = "category order is required")
    Long categoryOrder;
}
