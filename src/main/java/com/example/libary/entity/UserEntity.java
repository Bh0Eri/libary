package com.example.libary.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Setter
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    private String name;

    private String email;

    @OneToOne
    @MapsId
    private WalletLibary walletLibary;

    @OneToMany(mappedBy = "loan")
    private List<LoanEntity> loans = new ArrayList<>();


}
