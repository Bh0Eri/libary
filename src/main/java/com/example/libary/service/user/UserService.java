package com.example.libary.service.user;

import com.example.libary.dto.user.UserEntityDtoRequest;
import com.example.libary.dto.user.UserEntityDtoResponse;

import java.util.List;

public interface UserService {

    UserEntityDtoResponse create(UserEntityDtoRequest dto);

    List<UserEntityDtoResponse> findAll();

    UserEntityDtoResponse findById(Long id);

    UserEntityDtoResponse update(Long id, UserEntityDtoRequest dto);

    void delete(Long id);

}
