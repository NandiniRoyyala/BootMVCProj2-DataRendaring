package com.nt.service;

import com.nt.entity.BankAccount;

public interface IBankAccountMgmtService {
	public String openAccount(BankAccount account);
	public String withdrawAmount(long acno,double amount);
	public String depositeAmount(long acno,double amount);
	public BankAccount showAccountDetailsById(long acno);

}
