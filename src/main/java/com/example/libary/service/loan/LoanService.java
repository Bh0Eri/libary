package com.example.libary.service.loan;


import com.example.libary.dto.loan.LoanEntityDto;

import java.util.List;

public interface LoanService {

    LoanEntityDto create(long user_id, LoanEntityDto dto);

    List<LoanEntityDto> showAll();

    LoanEntityDto showOne(long id);

    List<LoanEntityDto> showUserId(long user_id);

    LoanEntityDto update(long id, LoanEntityDto dto);

    void delete(long id);

}
