package com.example.authintcation.dto.material;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MaterialRequestDto {
    @NotBlank(message = "Please enter material Name")
    @Size(min = 2, max = 100, message = "Material name must be between 2 and 100 characters")
    private String materialName;

    @NotNull(message = "please enter material order")
    @Positive(message = "please enter value greater than zero")
    private Long materialOrder;
}
