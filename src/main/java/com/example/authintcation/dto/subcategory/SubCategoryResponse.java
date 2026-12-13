package com.example.authintcation.dto.subcategory;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SubCategoryResponse{

    private Long id;

    private String subCategoryName;

    private Long parentCategoryId;

    private String parentCategoryName;

    private String subcategoryImage;

    private Long subcategoryOrder;

    private Boolean subcategoryStatus;
}
