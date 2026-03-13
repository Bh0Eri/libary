package com.example.libary.repository;

import com.example.libary.entity.LoanEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LoanEntityRepository extends JpaRepository<LoanEntity, Long> {

    List<LoanEntity> id(long id);

    List<LoanEntity> findByUserEntityId(Long userId);
}