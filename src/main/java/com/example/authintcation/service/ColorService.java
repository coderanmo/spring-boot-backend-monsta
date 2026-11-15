package com.example.authintcation.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.authintcation.entity.Color;
import com.example.authintcation.repository.ColorRepository;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public  class ColorService {
    private final ColorRepository colorRepo;

    public List<Color> getColor(){
        return colorRepo.findAll();
    }

    public Color saveColor(Color color){
      return  colorRepo.save(color);
    }
}