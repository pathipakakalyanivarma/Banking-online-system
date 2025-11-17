package com.main.service;

import java.util.List;
import java.util.stream.Collectors;

import javax.management.RuntimeErrorException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.main.Dto.AccountDto;
import com.main.entity.Account;
import com.main.mapper.AccountMapper;
import com.main.repository.IAccountRepository;

@Service
public class AccountServiceImpl implements IAccountService {

	@Autowired
	private IAccountRepository repo;
	
	@Override
	public AccountDto createAccount(AccountDto ac) {
		
		Account account=AccountMapper.mapToAccount(ac);
		Account savedAccount=repo.save(account);
		return AccountMapper.mapToAccountDto(savedAccount);
	}

	@Override
	public AccountDto getAccountById(Long id) {
		Account account=repo.findById(id).orElseThrow(()->new IllegalArgumentException("account does not exit"));
		return AccountMapper.mapToAccountDto(account);
	}

	@Override
	public AccountDto deposit(Long id, double amount) {
		Account account=repo.findById(id).orElseThrow(()->new IllegalArgumentException("account does not exits"));
		double total=account.getBalance()+amount;
		account.setBalance(total);
		Account savedAccount=repo.save(account);
		
		
		return AccountMapper.mapToAccountDto(savedAccount);
	}

	@Override
	public AccountDto with_draw(Long id, double amount) {
		Account account=repo.findById(id).orElseThrow(()->new IllegalArgumentException("account does not exits"));

		if(account.getBalance()<amount)
		{
			throw new IllegalArgumentException("Insuffient balence");
		}
	
			double total=account.getBalance()-amount;
			account.setBalance(total);
			Account savedaccount=repo.save(account);
			
		   return AccountMapper.mapToAccountDto(savedaccount);
	}

	@Override
	public List<AccountDto> getAllAccounts() {
	List<Account> list=repo.findAll();
	return list.stream().map((account)->AccountMapper.mapToAccountDto(account)).collect(Collectors.toList());
		 
	}

	@Override
	public void DeleteAccount(Long id) {
		Account account=repo.findById(id).orElseThrow(()->new IllegalArgumentException("account does not exit"));
		repo.deleteById(id);
	}


}
