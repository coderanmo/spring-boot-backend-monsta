package com.example.authintcation.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.example.authintcation.entity.Material;

public interface  MaterialRepository extends JpaRepository<Material,Long> {
    boolean existsByMaterialName(String materialName);
    boolean existsByMaterialOrder(Long materialOrder);
    
}
