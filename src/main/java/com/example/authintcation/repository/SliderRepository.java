package com.example.authintcation.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.authintcation.entity.Slider;

public interface SliderRepository extends JpaRepository<Slider,Long>{
    boolean existsBySliderOrder(Long sliderOrder);
}