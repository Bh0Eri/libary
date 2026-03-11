package com.example.libary.service.user;

import com.example.libary.dto.user.UserEntityDtoRequest;
import com.example.libary.dto.user.UserEntityDtoResponse;

import java.util.List;

public class UserServiceImp implements UserService{
    @Override
    public UserEntityDtoResponse create(UserEntityDtoRequest dto) {
        return null;
    }

    @Override
    public List<UserEntityDtoResponse> findAll() {
        return List.of();
    }

    @Override
    public UserEntityDtoResponse findById(Long id) {
        return null;
    }

    @Override
    public UserEntityDtoResponse update(Long id, UserEntityDtoRequest dto) {
        return null;
    }

    @Override
    public void delete(Long id) {

    }
}
