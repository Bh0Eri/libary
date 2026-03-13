package com.example.libary.service.user;

import com.example.libary.dto.user.UserEntityDtoRequest;
import com.example.libary.dto.user.UserEntityDtoResponse;
import com.example.libary.entity.UserEntity;
import com.example.libary.mapper.UserMapper;
import com.example.libary.repository.UserEntityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImp implements UserService{

    private final UserEntityRepository userEntityRepository;





    @Override
    public UserEntityDtoResponse create(UserEntityDtoRequest dto) {

        UserEntity user = UserMapper.toEntity(dto);

        UserEntity saved = userEntityRepository.save(user);

        return UserMapper.toDto(saved);
    }

    @Override
    public List<UserEntityDtoResponse> findAll() {
        return userEntityRepository.findAll()
                .stream()
                .map(UserMapper::toDto)
                .toList();
    }

    @Override
    public Optional<UserEntity> findById(Long id) {
        return userEntityRepository.findById(id);
    }

    @Override
    public UserEntityDtoResponse update(Long id, UserEntityDtoRequest dto) {

        UserEntity user = userEntityRepository.findById(id).
                orElseThrow(() -> new RuntimeException("User not found 404"));

        UserMapper.updateUser(dto, user);

        UserEntity update = userEntityRepository.save(user);


        return UserMapper.toDto(update);
    }

    @Override
    public void delete(Long id) {
        if (!userEntityRepository.existsById(id)){
            throw new RuntimeException("User not found");
        }
        userEntityRepository.deleteById(id);

    }
}
