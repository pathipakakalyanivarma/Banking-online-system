/**
 * 
 */
package com.main.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Entity
@Data
@Table(name="accounts")
@AllArgsConstructor
@NoArgsConstructor
@RequiredArgsConstructor
public class Account {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)

	private Long id;
	
	@Column(name="account_holder_name")
	@NonNull
	private String accountHolderNmae;
	
	@Column(name="account_balance")
	@NonNull
	private double balance;

}
