package com.example.authintcation.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity 
@Table(
    name = "slider",
    uniqueConstraints = {
        @UniqueConstraint(columnNames = "slider_order")
    }
)
@Getter 
@Setter 
@AllArgsConstructor
@NoArgsConstructor  
@Builder 
public class Slider {
    @Id 
    @GeneratedValue(strategy =GenerationType.IDENTITY)
    private Long id;
    
    @Column(name="slider_name", nullable = false) 
    private String sliderName;

    @Column(name="slider_image",nullable = false) 
    private String sliderImage;

    @Column(name = "slider_order",nullable = false,unique = true) 
    private Long sliderOrder;

    @Builder.Default 
    private Boolean sliderStatus=true;
}
