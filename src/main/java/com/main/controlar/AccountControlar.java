package com.main.controlar;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.main.Dto.AccountDto;
import com.main.service.IAccountService;

@RestController
@RequestMapping("/api/accounts")
public class AccountControlar {
	
	@Autowired
	private IAccountService serivce;
	
	// add account rest api
	@PostMapping
	public ResponseEntity<AccountDto> AddAccount(@RequestBody AccountDto accountdto)
	{
		return new ResponseEntity<>(serivce.createAccount(accountdto),HttpStatus.CREATED); 
	}
	
	//get account rest api
	@GetMapping("/{id}")
	public ResponseEntity<AccountDto> getAccountById(@PathVariable Long id)
	{
		AccountDto accountdto=serivce.getAccountById(id);
		
		return ResponseEntity.ok(accountdto);
	}
	
	//deposite rest api
	@PutMapping("/{id}/deposite")
	public  ResponseEntity<AccountDto>  deposit(@PathVariable Long id,@RequestBody Map<String,Double> request ){
		
		Double amount=request.get("amount");
		AccountDto dto=serivce.deposit(id, amount);
		return  ResponseEntity.ok(dto);
	}
	
	//withdraw rest api
	@PutMapping("/{id}/withdraw")
	public ResponseEntity<AccountDto> with_draw(@PathVariable Long id,@RequestBody Map<String,Double> request)
	{
		
		double amount=request.get("amount");
		AccountDto dto=serivce.with_draw(id, amount);
		
		return  ResponseEntity.ok(dto);
		
	}
	
	
	//getAll rest api
	@GetMapping
	public ResponseEntity<List<AccountDto>> getAllAccounts()
	{
		List<AccountDto> dto=serivce.getAllAccounts();
		return ResponseEntity.ok(dto);
	}
	//delete rest api
	@DeleteMapping("/{id}") 
	public ResponseEntity<String> DeleteAccount(Long id)
	{
		serivce.DeleteAccount(id);
		return ResponseEntity.ok("Account is deleted successfully!!");
	}

}
