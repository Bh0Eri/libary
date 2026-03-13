package com.example.libary.controller;

import com.example.libary.dto.user.UserEntityDtoRequest;
import com.example.libary.dto.user.UserEntityDtoResponse;
import com.example.libary.entity.UserEntity;
import com.example.libary.service.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("create")
    public UserEntityDtoResponse create(@RequestBody UserEntityDtoRequest dto){
        return userService.create(dto);
    }

    @GetMapping("show")
    public List<UserEntityDtoResponse> showAll(){
        return userService.findAll();
    }

    @GetMapping("show/{id}")
    public  Optional<UserEntity> showOne(@PathVariable long id){
        return userService.findById(id);
    }

    @PostMapping("update/{id}")
    public UserEntityDtoResponse update(@PathVariable long id, @RequestBody UserEntityDtoRequest dto){
        return userService.update(id, dto);
    }

    @DeleteMapping("delete/{id}")
    public void delete(@PathVariable long id){
        userService.delete(id);
    }

}
