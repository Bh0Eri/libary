package com.example.libary.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Builder
public class WalletLibary {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    private String code;

    private Date dateCreation;


    @OneToOne(mappedBy = "wallet", cascade = CascadeType.ALL)
    private UserEntity userEntity;
}
