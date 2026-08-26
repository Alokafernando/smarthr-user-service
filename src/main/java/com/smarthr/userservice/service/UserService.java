package com.smarthr.userservice.service;

import com.smarthr.userservice.dto.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserService {
    AuthResponse login(AuthRequest request);
    UserDto register(RegisterRequest request);
    UserDto getCurrentUser(String username);
    UserDto updateProfile(String username, UpdateProfileRequest request);
    void changePassword(String username, ChangePasswordRequest request);

    Page<UserDto> getAllUsers(Pageable pageable);
    UserDto getUserById(Long id);
    UserDto createUser(RegisterRequest request);
    UserDto updateUser(Long id, UpdateProfileRequest request);
    void deleteUser(Long id);
    UserDto updateUserStatus(Long id, String status);
}
