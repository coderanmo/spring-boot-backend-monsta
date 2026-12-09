package com.example.authintcation.dto.slider;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

/**
 * SliderRequestDto
 */

@Getter
@Setter
public class SliderRequestDto {

    @NotBlank(message ="please enter slider name")
    private String sliderName;
    
    @NotNull(message = "Slider order is required")
    @Positive(message = "Slider order must be greater than 0")
    private Long sliderOrder;

    private Boolean sliderStatus;
}
