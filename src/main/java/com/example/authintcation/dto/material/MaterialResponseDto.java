
package com.example.authintcation.dto.material;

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
public class MaterialResponseDto {
    private Long id;
    private String materialName;
    private Long materialOrder;
    private Boolean materialStatus;
}
