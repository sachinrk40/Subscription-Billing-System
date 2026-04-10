package com.sbs.mapper;

import com.sbs.dto.request.UserRequest;
import com.sbs.dto.response.UserResponse;
import com.sbs.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

//    UserRequest(DTO) to User(Entity)
    public User toEntity(UserRequest request) {
        return User.builder()
                .email(request.getEmail())
                .password(request.getPassword()) // hashed in service
                .role(request.getRole())
                .build();
    }

//    User(Entity) to UserResponse(DTO)
    public UserResponse toResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .email(user.getEmail())
                .role(user.getRole())
                .build();
    }

}