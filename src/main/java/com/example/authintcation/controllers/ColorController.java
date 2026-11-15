package com.example.authintcation.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.authintcation.entity.Color;
import com.example.authintcation.service.ColorService;

import lombok.RequiredArgsConstructor;

@RestController 
@RequestMapping ("/web/color")
@RequiredArgsConstructor 
public class ColorController {
    private  final ColorService  service;
    @GetMapping("/view")
    public List<Color> getColors(){
        return  service.getColor();
    } 

    @PostMapping("/create")
    public Color saveColor(@RequestBody  Color color){
       return  service.saveColor(color);
    } 
}
