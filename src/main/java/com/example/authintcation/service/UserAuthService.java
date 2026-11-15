package com.example.authintcation.service;

import com.example.authintcation.dto.RegisterUserAuthDto;
import com.example.authintcation.dto.UserAuthResponse;
import com.example.authintcation.entity.UserAuthEntity;
import com.example.authintcation.repository.UserAuthRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;

@Service
@RequiredArgsConstructor  
public class UserAuthService {
    private  final UserAuthRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public UserAuthResponse register(RegisterUserAuthDto request) {
        if (userRepository.existsByUserEmail(request.getUserEmail())) {
            throw new IllegalArgumentException("An account with this email already exists");
        }

        UserAuthEntity user = UserAuthEntity.builder()
                .userName(request.getUserName())
                .userEmail(request.getUserEmail())
                .userPhone(request.getUserPhone())
                .userPassword(passwordEncoder.encode(request.getUserPassword()))
                .build();
        UserAuthEntity savedUser = userRepository.save(user);

        return UserAuthResponse.builder()
                .id(savedUser.getId())
                .userName(savedUser.getUserName())
                .userEmail(savedUser.getUserEmail())
                .message("Registration successful")
                .build();
    }
}
