package com.example.authintcation.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.authintcation.dto.ResponseDto;
import com.example.authintcation.dto.category.CategoryRequestDto;
import com.example.authintcation.dto.category.CategoryResponseDto;
import com.example.authintcation.entity.ParentCategory;
import com.example.authintcation.repository.CategoryRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional

public class CategoryService {
    private final CategoryRepository createRepository;

    public CategoryResponseDto createCategory(CategoryRequestDto dto) {
        if (createRepository.existsByCategoryOrder(dto.getCategoryOrder())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "category order already exists");
        }

        ParentCategory category = new ParentCategory();
        category.setCategoryName(dto.getCategoryName());
        category.setCategoryImage(dto.getCategoryImage());
        category.setCategoryOrder(dto.getCategoryOrder());
        ParentCategory saveCategory = createRepository.save(category);
        return new CategoryResponseDto(
                saveCategory.getId(),
                saveCategory.getCategoryName(),
                saveCategory.getCategoryImage(),
                saveCategory.isCategoryStatus(),
                saveCategory.getCategoryOrder());
    }

    // get all prodcut
    @Transactional
    public List<CategoryResponseDto> getAllCategories() {
        return createRepository.findAll().stream()
                .map(category -> new CategoryResponseDto(
                        category.getId(),
                        category.getCategoryName(),
                        category.getCategoryImage(),
                        category.isCategoryStatus(),
                        category.getCategoryOrder()))
                .toList();
    }

    // get product by id

    @Transactional
    public CategoryResponseDto getCategoryById(Long id) {
        ParentCategory category = createRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Category not found"));

               System.out.println(category);         

        return new CategoryResponseDto(
                category.getId(),
                category.getCategoryName(),
                category.getCategoryImage(),
                category.isCategoryStatus(),
                category.getCategoryOrder());
    }
    public ResponseDto getDeleteProductId(Long id) {
        ParentCategory category = createRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Category not found"));

        createRepository.delete(category);

        ResponseDto response = new ResponseDto();
        response.setStatus(true);
        response.setMessage("Category deleted successfully");
        return response;
    }
}
