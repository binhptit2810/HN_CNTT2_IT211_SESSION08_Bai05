package com.attraction.session08_bai05.repository;

import com.attraction.session08_bai05.entity.AccountBalance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountBalanceRepository
        extends JpaRepository<AccountBalance, String> {
}