package com.example.libary.dto.wallet;

import com.example.libary.entity.UserEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Value;

import java.io.Serializable;
import java.util.Date;

/**
 * DTO for {@link com.example.libary.entity.WalletLibary}
 */
@Value
@AllArgsConstructor
@Data
@Builder
public class WalletLibaryDto implements Serializable {
    private String code;
    private Date dateCreation;
    private UserEntity userEntity;
}