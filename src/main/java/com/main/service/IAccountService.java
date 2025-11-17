package com.main.service;

import java.util.List;

import com.main.Dto.AccountDto;

public interface IAccountService {
	
	public AccountDto  createAccount(AccountDto ac);
	
	public AccountDto getAccountById(Long id);
	
	public AccountDto deposit(Long id,double amount);
	public AccountDto with_draw(Long id,double amount);
	public List<AccountDto> getAllAccounts();
	
	public void DeleteAccount(Long id);

}
