package com.sbs.service.impl;

import com.sbs.dto.request.UserRequest;
import com.sbs.dto.response.UserResponse;
import com.sbs.entity.User;
import com.sbs.enums.RoleType;
import com.sbs.exception.BadRequestException;
import com.sbs.exception.ResourceNotFoundException;

import com.sbs.mapper.UserMapper;
import com.sbs.repository.UserRepository;
import com.sbs.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    // ================= CREATE USER =================
    @Override
    public UserResponse createUser(UserRequest request) {

        // Validation
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BadRequestException("Email already exists");
        }

        // DTO -> Entity
        User user = userMapper.toEntity(request);
        user.setEmail(request.getEmail());
        // 🔐 Hash password
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());  // ROLE_ADMIN / ROLE_USER

        // Entity -> DTO and Save
        return userMapper.toResponse(userRepository.save(user));
    }

    // ================= GET ALL USERS WITH PAGINATION =================
    @Override
    public Page<UserResponse> getAllUsers(int  page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());

        return userRepository.findAll(pageable)
                .map(userMapper::toResponse);
    }

    // ================= GET USER BY ID =================
    @Override
    public UserResponse getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));

        return userMapper.toResponse(user);
    }

    // ================= UPDATE USER BY ID =================
    @Override
    public UserResponse updateUser(Long id, UserRequest request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        user.setEmail(request.getEmail());
        user.setRole(request.getRole());

        /*if (request.getPassword() != null) {
            user.setPassword(passwordEncoder.encode(request.getPassword()));
        }*/

        return userMapper.toResponse(userRepository.save(user));
    }

    // ================= DELETE USER BY ID =================
    @Override
    public void deleteUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        userRepository.deleteById(id);
    }

}

