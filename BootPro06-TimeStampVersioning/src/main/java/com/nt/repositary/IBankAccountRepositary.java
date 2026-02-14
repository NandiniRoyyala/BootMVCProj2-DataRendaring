package com.nt.repositary;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nt.entity.BankAccount;

public interface IBankAccountRepositary extends JpaRepository<BankAccount, Long> {

}
