package com.example.libary.service.loan;

import com.example.libary.dto.loan.LoanEntityDto;
import com.example.libary.entity.LoanEntity;
import com.example.libary.entity.UserEntity;
import com.example.libary.mapper.LoanMapper;
import com.example.libary.repository.LoanEntityRepository;
import com.example.libary.repository.UserEntityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class LoanServiceImp implements LoanService {

    private final LoanEntityRepository loanEntityRepository;
    private final UserEntityRepository userEntityRepository;

    @Override
    public LoanEntityDto create(long user_id, LoanEntityDto dto) {

        UserEntity user = userEntityRepository.findById(user_id)
                .orElseThrow(() -> new RuntimeException("User not found 404"));

        LoanEntityDto loan = LoanMapper.toEntity(dto);

        loan.



        return LoanMapper.toDto(save);
    }

    @Override
    public List<LoanEntityDto> showAll() {
        return List.of();
    }

    @Override
    public LoanEntityDto showOne(long id) {
        return null;
    }

    @Override
    public List<LoanEntityDto> showUserId(long user_id) {
        return List.of();
    }

    @Override
    public LoanEntityDto update(long id, LoanEntityDto dto) {
        return null;
    }

    @Override
    public void delete(long id) {

    }
}
