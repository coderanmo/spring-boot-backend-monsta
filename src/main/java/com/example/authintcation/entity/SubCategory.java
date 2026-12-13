package com.example.authintcation.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="subcategory",
    uniqueConstraints ={
        @UniqueConstraint(columnNames="subcategory_order")
    }
)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SubCategory {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   Long id; 

   @Column(name="subcategory_name",nullable = false)
   private String subCategoryName;

   @JoinColumn(name = "parent_category_id", nullable = false)
   @ManyToOne(fetch = FetchType.LAZY)
   private ParentCategory parentCategory;

   @Column(nullable = false,name="subcategory_image")
   private String subcategoryImage;

   @Column(nullable = false,name="subcategory_order")
   private Long subcategoryOrder;

   @Column(name = "subcategory_status")
   @Builder.Default
   private  Boolean subcategoryStatus=true;
}
