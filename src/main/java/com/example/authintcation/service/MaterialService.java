package com.example.authintcation.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.authintcation.dto.material.MaterialRequestDto;
import com.example.authintcation.dto.material.MaterialResponseDto;
import com.example.authintcation.entity.Material;
import com.example.authintcation.exception.CommanException;
import com.example.authintcation.repository.MaterialRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MaterialService {
    private final MaterialRepository materialRepo;

    public MaterialResponseDto createMaterial(MaterialRequestDto dto){
         if(materialRepo.existsByMaterialName(dto.getMaterialName())){
            throw new CommanException("material name already exist "+dto.getMaterialName());
         }
         if (materialRepo.existsByMaterialOrder(dto.getMaterialOrder())) {
            throw new CommanException("material order already exists " + dto.getMaterialOrder());
         }
         Material material=new Material();
         material.setMaterialName(dto.getMaterialName());
         material.setMaterialOrder(dto.getMaterialOrder());

         Material savedMaterial=materialRepo.save(material);
         return  toMapResponseDto(savedMaterial);

    }

    public List<MaterialResponseDto> viewMaterial(MaterialRequestDto dto){
        return materialRepo.findAll()
                .stream()
                .map(this::toMapResponseDto)
                .toList();
    }


    // to repsonse dto
    private MaterialResponseDto toMapResponseDto(Material material) {

        MaterialResponseDto dto = new MaterialResponseDto();

        dto.setId(material.getId());
        dto.setMaterialName(material.getMaterialName());
        dto.setMaterialOrder(material.getMaterialOrder());
        dto.setMaterialStatus(material.getMaterialStatus());
        return dto;
    }

}
