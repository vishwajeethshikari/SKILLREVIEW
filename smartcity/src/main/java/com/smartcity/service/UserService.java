package com.smartcity.service;

import com.smartcity.dto.UserRequestDto;
import com.smartcity.dto.UserResponseDto;
import com.smartcity.entity.User;
import com.smartcity.repository.UserRepository;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    @Autowired
    private ModelMapper mapper;

    // ✅ REGISTER USER (FIXED ROLE ISSUE)
    public UserResponseDto register(UserRequestDto dto) {

        User user = mapper.map(dto, User.class);

        // ✅ FIX: Take role from request (ADMIN / USER)
        if (dto.getRole() != null && !dto.getRole().isEmpty()) {
            user.setRole(dto.getRole().toUpperCase());
        } else {
            user.setRole("USER"); // default
        }

        User saved = repo.save(user);

        return mapper.map(saved, UserResponseDto.class);
    }

    // ✅ LOGIN USER
    public UserResponseDto login(UserRequestDto dto) {

        User user = repo.findByEmail(dto.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // ❗ Simple password check (for now)
        if (!user.getPassword().equals(dto.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        return mapper.map(user, UserResponseDto.class);
    }
}