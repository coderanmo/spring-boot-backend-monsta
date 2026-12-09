package com.example.authintcation.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.authintcation.entity.ParentCategory;

public interface CategoryRepository extends JpaRepository<ParentCategory, Long> {
    boolean existsByCategoryOrder(Long categoryOrder);
}