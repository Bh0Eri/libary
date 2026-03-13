package com.example.libary.mapper;

import com.example.libary.dto.wallet.WalletLibaryDto;
import com.example.libary.entity.WalletLibary;

public class WalletMapper {

//    public static WalletLibaryDto toDto(WalletLibary dto){
//        return WalletLibary.builder()
//                .code(dto.getCode())
//                .dateCreation(dto.getDateCreation())
//                .build();
//    }
//    public static WalletLibaryDto toEntity(WalletLibary wallet){
//        return WalletLibaryDto.builder()
//                .code(wallet.getCode())
//                .dateCreation(wallet.getDateCreation())
//                .userEntity(wallet.getUserEntity())
//                .build();
//
//    }

    public static WalletLibary toEntity(WalletLibaryDto dto){
        return WalletLibary.builder()
                .code(dto.getCode())
                .dateCreation(dto.getDateCreation())
                .build();
    }

    public static WalletLibaryDto toDto(WalletLibary wallet){
        return WalletLibaryDto.builder()
                .code(wallet.getCode())
                .dateCreation(wallet.getDateCreation())
                .userEntity(wallet.getUserEntity())
                .build();
    }

}
