package com.example.authintcation.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.authintcation.entity.UserAuthEntity;

public interface UserAuthRepository extends  JpaRepository<UserAuthEntity,Long> {
    Optional<UserAuthEntity> findByUserEmail(String userEmail);
    
    boolean existsByUserEmail(String userEmail);
}
