package com.example.libary.service.loan;


import com.example.libary.dto.loan.LoanEntityDto;
import com.example.libary.entity.LoanEntity;

import java.util.List;
import java.util.Optional;

public interface LoanService {

    LoanEntityDto createLoan(long user_id, LoanEntityDto dto);

    List<LoanEntityDto> showAll();

    Optional<LoanEntity> showOne(long id);

    List<LoanEntityDto> showUserId(long user_id);

    LoanEntityDto update(long id, LoanEntityDto dto);

    void delete(long id);

}
