package com.main.mapper;

import com.main.Dto.AccountDto;
import com.main.entity.Account;

public class AccountMapper {
 public  static Account mapToAccount(AccountDto dto)
 {
	 Account account=new Account(
			 dto.getId(),
			 dto.getAccountHolderName(),
			 dto.getBalance()
			 );
	 
	 return account;
 }
 public static AccountDto mapToAccountDto(Account account)
 {
	 AccountDto accountdto=new AccountDto(
			 account.getId(),
			 account.getAccountHolderNmae(),
			 account.getBalance()
			 
			 );
	return accountdto;
			 
 }
 
}
