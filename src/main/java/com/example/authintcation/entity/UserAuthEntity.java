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
@Table(name="userauth")
@Getter 
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder  
public class UserAuthEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)  
    private Long id;

    @Column (nullable = false, length = 50)
    private String userName;

    @Column (nullable =  false, unique = true)
    private String userEmail;

    @Column (nullable =  false,unique = true)
    private Long userPhone;

    @Column (nullable = false )
    private String userPassword;
}
