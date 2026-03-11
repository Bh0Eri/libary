package com.example.libary.repository;

import com.example.libary.entity.WalletLibary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WalletLibaryRepository extends JpaRepository<WalletLibary, Long> {
}