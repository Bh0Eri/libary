package com.example.libary.mapper;

import com.example.libary.dto.user.UserEntityDtoRequest;
import com.example.libary.dto.user.UserEntityDtoResponse;
import com.example.libary.entity.UserEntity;

public class UserMapper {

    public static UserEntity toEntity(UserEntityDtoRequest dto) {
        return UserEntity.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .build();
    }

    public static UserEntityDtoResponse toDto(UserEntity user) {
        return UserEntityDtoResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .build();
    }
    public static void updateUser(UserEntityDtoRequest dto, UserEntity entity){
        entity.setName(dto.getName());
        entity.setEmail(dto.getEmail());

    }
}