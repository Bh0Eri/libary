package com.example.libary.service.wallet;

import com.example.libary.dto.wallet.WalletLibaryDto;
import com.example.libary.entity.UserEntity;
import com.example.libary.entity.WalletLibary;
import com.example.libary.mapper.WalletMapper;
import com.example.libary.repository.UserEntityRepository;
import com.example.libary.repository.WalletLibaryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class WalletServiceImp implements WalletService{


    private final WalletLibaryRepository walletLibaryRepository;
    private final UserEntityRepository userEntityRepository;




    @Override
    public WalletLibaryDto create(long user_id, WalletLibaryDto dto) {

        UserEntity user = userEntityRepository.findById(user_id)
                .orElseThrow(() -> new RuntimeException("User not found 404"));

        WalletLibary wallet = WalletMapper.toEntity(dto);

        wallet.setUserEntity(user);

        WalletLibary saved = walletLibaryRepository.save(wallet);

        return WalletMapper.toDto(saved);
    }
}
