package com.example.authintcation.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.authintcation.dto.subcategory.SubCategoryRequest;
import com.example.authintcation.dto.subcategory.SubCategoryResponse;
import com.example.authintcation.service.SubCategoryService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("web/subcategory")
@RequiredArgsConstructor
@Validated
public class SubCategoryController {
   private  final SubCategoryService subService;

    
   @PostMapping("/create")
   public ResponseEntity<SubCategoryResponse> createSubCategory(@Valid @RequestBody SubCategoryRequest request) {
      SubCategoryResponse response = subService.createSubCategory(request);
      return ResponseEntity.status(HttpStatus.CREATED).body(response);
   }

}
