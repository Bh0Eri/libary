package com.example.libary.mapper;

import com.example.libary.dto.loan.LoanEntityDto;
import com.example.libary.entity.LoanEntity;

public class LoanMapper {

    public static LoanEntity toDto(LoanEntityDto dto){
        return LoanEntity.builder()
                .book(dto.getBook())
                .dateLoan(dto.getDateLoan())
                .dateReturn(dto.getDateReturn())
                .userEntity(dto.getUserEntity())
                .build();
    }
    public static LoanEntityDto toEntity(@org.jetbrains.annotations.UnknownNullability LoanEntityDto loan){
        return LoanEntityDto.builder()
                .book(loan.getBook())
                .dateLoan(loan.getDateLoan())
                .dateReturn(loan.getDateReturn())
                .userEntity(loan.getUserEntity())
                .build();
    }
}
