package com.example.authintcation.dto.slider;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class SliderResponseDto {
   private Long id;
   private String sliderName;
   private String sliderImage;
   private Long sliderOrder;
   private Boolean sliderStatus;
}

