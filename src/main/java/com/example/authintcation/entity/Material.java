package com.example.authintcation.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="material")
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class Material {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;

    @Column(name = "material_name", nullable = false,unique = true)
    private String materialName;
    
    @Column(name = "material_order",nullable = false,unique = true)
    private Long materialOrder;

    @Builder.Default
    @Column(name = "material_status",nullable = false)
    private Boolean materialStatus=true;
}
