package com.example.authintcation.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.authintcation.dto.material.MaterialRequestDto;
import com.example.authintcation.dto.material.MaterialResponseDto;
import com.example.authintcation.service.MaterialService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestBody;

@RequestMapping("/web/material")
@RestController
@RequiredArgsConstructor
public class MaterialConroller {
    private  final MaterialService materialService;
    
    @PostMapping("/create")
    public  ResponseEntity<MaterialResponseDto> createMateral(@Valid @RequestBody MaterialRequestDto dto){
      MaterialResponseDto response=materialService.createMaterial(dto);
      return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
