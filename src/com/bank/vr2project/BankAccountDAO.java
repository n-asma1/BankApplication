package com.bank.vr2project;

import java.util.*;
public class BankAccountDAO {
	private Map<String, BankAccountDTO> accountMap = new HashMap<>() ;

	public void openAccount(BankAccountDTO account) {
		accountMap.put(account.getUsername(),account);
		System.out.println("A new account is created");
		
	}

	public BankAccountDTO getAccount(String username) {
		
		return accountMap.get(username);
	}

	//DAO class method
	public void updateAcc(BankAccountDTO acc) {
		accountMap.put(acc.getUsername(), acc);
		System.out.println("After deposit new balance: "+acc.getBalance());
		
	}

	public void getAllAccount() {
		List<BankAccountDTO> all=new ArrayList<>(accountMap.values());
		for(BankAccountDTO acc:all) {
			System.out.println(acc);
		}
		
	}
	
}

