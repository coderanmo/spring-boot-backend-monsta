package com.example.authintcation.dto.category;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter 
@Setter 
@AllArgsConstructor 

public class CategoryResponseDto {
    Long id;
    private String categoryName;
    private  String categoryImage;
    private Boolean categoryStatus;
    private Long categoryOrder;
}
