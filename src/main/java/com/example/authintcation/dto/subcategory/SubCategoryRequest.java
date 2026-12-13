
package com.example.authintcation.dto.subcategory;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SubCategoryRequest {

    @NotBlank(message = "Subcategory name is required")
    private String subCategoryName;

    @NotNull(message = "Parent category ID is required")
    private Long parentCategoryId;

    @NotBlank(message = "Subcategory image is required")
    private String subcategoryImage;

    @NotNull(message = "Subcategory order is required")
    @Positive(message = "Order must be greater than zero")
    private Long subcategoryOrder;

    private Boolean subcategoryStatus = true;
}
