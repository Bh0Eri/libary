package com.example.libary.mapper;

import com.example.libary.dto.loan.LoanEntityDto;
import com.example.libary.entity.LoanEntity;

public class LoanMapper {

    public static LoanEntityDto toDto(LoanEntity dto){
        return LoanEntityDto.builder()
                .book(dto.getBook())
                .dateLoan(dto.getDateLoan())
                .dateReturn(dto.getDateReturn())
                .userEntity(dto.getUserEntity())
                .build();
    }
    public static LoanEntity toEntity(LoanEntityDto loan){
        return LoanEntity.builder()
                .book(loan.getBook())
                .dateLoan(loan.getDateLoan())
                .dateReturn(loan.getDateReturn())
                .userEntity(loan.getUserEntity())
                .build();
    }
    public static void updateLoan(LoanEntityDto dto, LoanEntity entity) {

        entity.setBook(dto.getBook());
        entity.setDateLoan(dto.getDateLoan());
        entity.setDateReturn(dto.getDateReturn());

    }
}
