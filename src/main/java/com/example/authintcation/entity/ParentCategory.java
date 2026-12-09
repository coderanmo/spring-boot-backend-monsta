package com.example.authintcation.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity 
@Table(
    name = "category",
    uniqueConstraints = {
        @UniqueConstraint(columnNames = "category_order")
    }
)
@Getter 
@Setter 
@NoArgsConstructor 
@AllArgsConstructor 
@Builder 
public class ParentCategory {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    
    @Column (name="category_name",nullable = false)

    private String categoryName;

    @Column (name="category_image",nullable = false)
    private String categoryImage;

    @Builder.Default
    @Column(name="category_status") 
    private boolean categoryStatus=true;

    @Column(name = "category_order",nullable = false,unique = true)
    private Long categoryOrder; 
}
