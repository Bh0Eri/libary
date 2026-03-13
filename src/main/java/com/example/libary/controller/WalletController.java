package com.example.libary.controller;

import com.example.libary.dto.wallet.WalletLibaryDto;
import com.example.libary.service.wallet.WalletService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/wallets")
@RequiredArgsConstructor
public class WalletController {

    private final WalletService walletService;

    @PostMapping("/create/{user_id}")
    public WalletLibaryDto createWallet(@PathVariable long user_id, @RequestBody WalletLibaryDto dto){
        return walletService.create(user_id, dto);
    }
}
