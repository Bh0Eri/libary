package com.example.libary.dto.wallet;

import com.example.libary.entity.UserEntity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.io.Serializable;
import java.util.Date;

/**
 * DTO for {@link com.example.libary.entity.WalletLibary}
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class WalletLibaryDto implements Serializable {
    @NotNull
    private String code;
    @NotNull
    private Date dateCreation;

    private UserEntity userEntity;

}