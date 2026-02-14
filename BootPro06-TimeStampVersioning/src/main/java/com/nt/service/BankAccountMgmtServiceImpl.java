package com.nt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.BankAccount;
import com.nt.repositary.IBankAccountRepositary;

@Service
public class BankAccountMgmtServiceImpl implements IBankAccountMgmtService {

	@Autowired
	private IBankAccountRepositary accountRepo;
	@Override
	public String openAccount(BankAccount account) {
		//save the object
		account.setUpdatedBy(System.getProperty("os.name"));
		long idVal=accountRepo.save(account).getAcno();
		return "Account is opened having account number::"+idVal;
		
	}
	@Override
	public String withdrawAmount(long acno, double amount) {
		BankAccount account=accountRepo.findById(acno).orElseThrow(()->new illegalArgumentException("invalid account number"));
		//modify the balaence
		account.setBalance(account.getBalance()-amount);
		account.setUpdatedBy(System.getProperty("user.name"));
		//update the object
		accountRepo.save(account);
		
		return amount+"is withdraw from the account"+acno;
	}
	@Override
	public String depositeAmount(long acno, double amount) {
		
		BankAccount account=accountRepo.findById(acno).orElseThrow(()->new illegalArgumentException("invalid account number"));
		//modify the balaence
		account.setBalance(account.getBalance()+amount);
		account.setUpdatedBy(System.getProperty("user.name"));
		
		//update the object
		accountRepo.save(account);
		
		return amount+"is deposited into the account"+acno;
	}
	@Override
	public BankAccount showAccountDetailsById(long acno) {
		//load object
		BankAccount account=accountRepo.findById(acno).orElseThrow(()->new illegalArgumentException("invalid account number"));
		return account;
	}
	}


