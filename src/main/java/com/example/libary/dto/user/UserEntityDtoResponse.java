package com.example.libary.dto.user;

import com.example.libary.entity.WalletLibary;
import lombok.*;

import java.io.Serializable;


@Value
@AllArgsConstructor
@NoArgsConstructor(force = true)
@Data
@Builder
public class UserEntityDtoResponse {
    private long id;
    private String name;
    private String email;


}