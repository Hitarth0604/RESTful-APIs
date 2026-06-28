package com.example.usersapi.service;

import com.example.usersapi.dto.UserRequestDTO;
import com.example.usersapi.dto.UserResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserService {
    UserResponseDTO createUser(UserRequestDTO request);
    Page<UserResponseDTO> getAllUsers(String search, Pageable pageable);
    UserResponseDTO getUserById(Long id);
    UserResponseDTO updateUser(Long id, UserRequestDTO request);
    void deleteUser(Long id);
}
