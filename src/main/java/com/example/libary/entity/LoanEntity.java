package com.example.libary.entity;


import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class LoanEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    private String book;

    private Date dateLoan;

    private Date dateReturn;


    @ManyToOne
    @JoinColumn(name = "user_id")
    private UserEntity userEntity;

}
