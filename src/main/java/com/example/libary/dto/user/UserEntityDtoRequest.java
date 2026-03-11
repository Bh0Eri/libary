package com.example.libary.dto.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.io.Serializable;

/**
 * DTO for {@link com.example.libary.entity.UserEntity}
 */
@Value
@AllArgsConstructor
@Data
@Builder
public class UserEntityDtoRequest implements Serializable {
    @NotNull
    private String name;
    @NotNull
    @Email
    private String email;
}