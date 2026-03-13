package com.example.libary.service.loan;

import com.example.libary.dto.loan.LoanEntityDto;
import com.example.libary.entity.LoanEntity;
import com.example.libary.entity.UserEntity;
import com.example.libary.mapper.LoanMapper;
import com.example.libary.repository.LoanEntityRepository;
import com.example.libary.repository.UserEntityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class LoanServiceImp implements LoanService {

    @Autowired
    private final LoanEntityRepository loanEntityRepository;

    @Autowired
    private final UserEntityRepository userEntityRepository;

    @Override
    public LoanEntityDto createLoan(long user_id, LoanEntityDto dto) {

        UserEntity user = userEntityRepository.findById(user_id)
                .orElseThrow(() -> new RuntimeException("User not found 404"));

        LoanEntity loan = LoanMapper.toEntity(dto);

        loan.setUserEntity(user);

        LoanEntity saved = loanEntityRepository.save(loan);

        return LoanMapper.toDto(saved);
    }

    @Override
    public List<LoanEntityDto> showAll() {
        return loanEntityRepository.findAll()
                .stream()
                .map(LoanMapper::toDto)
                .toList();
    }

    @Override
    public Optional<LoanEntity> showOne(long id) {
        return loanEntityRepository.findById(id);
    }

    @Override
    public List<LoanEntityDto> showUserId(long user_id) {
        return loanEntityRepository.findByUserEntityId(user_id)
                .stream()
                .map(LoanMapper::toDto)
                .toList();
    }

    @Override
    public LoanEntityDto update(long id, LoanEntityDto dto) {
        LoanEntity loan = loanEntityRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Loan not found 404"));

        LoanMapper.updateLoan(dto, loan);

        LoanEntity update = loanEntityRepository.save(loan);

        return LoanMapper.toDto(update);
    }

    @Override
    public void delete(long id) {
        if (!loanEntityRepository.existsById(id)){
            throw new RuntimeException("Loan not found 404");
        }
        loanEntityRepository.deleteById(id);

    }
}
