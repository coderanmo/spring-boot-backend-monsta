package com.example.authintcation.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.authintcation.entity.SubCategory;

public interface SubCategoryRepository extends  JpaRepository<SubCategory,Long>{

    boolean existsBySubcategoryOrder(Long subcategoryOrder);
    
}
