package com.example.libary.service.wallet;

import com.example.libary.dto.wallet.WalletLibaryDto;

public interface WalletService {

    WalletLibaryDto create(long user_id, WalletLibaryDto dto);
}
