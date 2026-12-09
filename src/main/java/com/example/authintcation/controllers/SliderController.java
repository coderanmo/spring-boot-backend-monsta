package com.example.authintcation.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;

import com.example.authintcation.dto.slider.SliderRequestDto;
import com.example.authintcation.dto.slider.SliderResponseDto;
import com.example.authintcation.service.SliderService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/web/slider")
@RequiredArgsConstructor
@Validated
public class SliderController {
    private final SliderService sliderService;

    // create slider
    @PostMapping(value = "/create", consumes = "multipart/form-data")
    public ResponseEntity<SliderResponseDto> createSlider(
            @Valid @RequestPart("dto") SliderRequestDto dto,
            @RequestPart("file") MultipartFile file) {
       SliderResponseDto response=sliderService.insertSlider(dto, file);

       return  ResponseEntity.ok(response);
    }

    // find all slider
    @GetMapping("/view")
    public ResponseEntity<List<SliderResponseDto>> viewAllSlider() {
       List<SliderResponseDto> response=sliderService.findAllSlider();

        return  ResponseEntity.ok(response);
    }

    // find id by slider
    @GetMapping("/id/{id}")
    public ResponseEntity<SliderResponseDto> getSliderById(@PathVariable Long id) {
      SliderResponseDto response=sliderService.getSliderById(id);
       
      return  ResponseEntity.ok(response);
    }

    // delete by id
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<SliderResponseDto> deleteBySlider(@PathVariable Long id) {
      SliderResponseDto response=sliderService.deleteBySlider(id);

      return  ResponseEntity.ok(response);
    }
   

    // update data
    @PutMapping(value = "/update/{id}", consumes = "multipart/form-data")
    public ResponseEntity<SliderResponseDto> updateBySlider(
            @Valid @RequestPart("dto") SliderRequestDto dto,
            @RequestPart(value = "file", required = false) MultipartFile file,
            @PathVariable Long id) {
        SliderResponseDto response = sliderService.updateBySlider(dto, file, id);
        return ResponseEntity.ok(response);
    }

    // status update 

    @PutMapping ("/status-update/{id}")
    public ResponseEntity<SliderResponseDto> updateStatusBySlider(@PathVariable Long id){
        SliderResponseDto response=sliderService.updateStatusBySlider(id);
        return  ResponseEntity.ok(response);
    }
}
