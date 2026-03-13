package com.example.libary.service.user;

import com.example.libary.dto.user.UserEntityDtoRequest;
import com.example.libary.dto.user.UserEntityDtoResponse;
import com.example.libary.entity.UserEntity;

import java.util.List;
import java.util.Optional;

public interface UserService {

    UserEntityDtoResponse create(UserEntityDtoRequest dto);

    List<UserEntityDtoResponse> findAll();

    Optional<UserEntity> findById(Long id);

    UserEntityDtoResponse update(Long id, UserEntityDtoRequest dto);

    void delete(Long id);

}
