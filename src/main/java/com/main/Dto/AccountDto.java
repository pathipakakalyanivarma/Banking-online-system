package com.main.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Data
@AllArgsConstructor
public class AccountDto {

	
	private Long id;
	private String accountHolderName;
	private double balance;
}
