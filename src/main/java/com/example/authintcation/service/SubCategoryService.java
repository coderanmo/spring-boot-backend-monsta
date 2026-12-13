package com.example.authintcation.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.authintcation.dto.subcategory.SubCategoryRequest;
import com.example.authintcation.dto.subcategory.SubCategoryResponse;
import com.example.authintcation.entity.ParentCategory;
import com.example.authintcation.entity.SubCategory;
import com.example.authintcation.repository.CategoryRepository;
import com.example.authintcation.repository.SubCategoryRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class SubCategoryService {
    private final SubCategoryRepository subRepo;
    private final CategoryRepository categoryRepo;

    public SubCategoryResponse createSubCategory(SubCategoryRequest dto) {
        if (subRepo.existsBySubcategoryOrder(dto.getSubcategoryOrder())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Subcategory order already exists");
        }

        ParentCategory parentCategory = categoryRepo.findById(dto.getParentCategoryId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Parent category not found"));

        SubCategory subCategory = new SubCategory();
        subCategory.setSubCategoryName(dto.getSubCategoryName());
        subCategory.setParentCategory(parentCategory);
        subCategory.setSubcategoryImage(dto.getSubcategoryImage());
        subCategory.setSubcategoryOrder(dto.getSubcategoryOrder());
        subCategory.setSubcategoryStatus(dto.getSubcategoryStatus() == null ? true : dto.getSubcategoryStatus());

        return toResponse(subRepo.save(subCategory));
    }

    private SubCategoryResponse toResponse(SubCategory subCategory) {
        return SubCategoryResponse.builder()
                .id(subCategory.getId())
                .subCategoryName(subCategory.getSubCategoryName())
                .parentCategoryId(subCategory.getParentCategory().getId())
                .parentCategoryName(subCategory.getParentCategory().getCategoryName())
                .subcategoryImage(subCategory.getSubcategoryImage())
                .subcategoryOrder(subCategory.getSubcategoryOrder())
                .subcategoryStatus(subCategory.getSubcategoryStatus())
                .build();
    }
}
