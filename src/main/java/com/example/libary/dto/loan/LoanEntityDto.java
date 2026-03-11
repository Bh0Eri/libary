package com.example.libary.dto.loan;

import com.example.libary.entity.UserEntity;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Value;

import java.io.Serializable;
import java.util.Date;

/**
 * DTO for {@link com.example.libary.entity.LoanEntity}
 */
@Value
@AllArgsConstructor
@Data
@Builder
public class LoanEntityDto implements Serializable {
    private long id;
    @NotNull
    private String book;
    @Past
    private Date dateLoan;
    @Future
    private Date dateReturn;
    private UserEntity userEntity;
}