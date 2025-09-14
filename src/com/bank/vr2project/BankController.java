package com.bank.vr2project;

public class BankController {
	private BankAccountDAO dao = new BankAccountDAO();

	public void showAccount(String username) {
		BankAccountDTO account=dao.getAccount(username);
		System.out.println(account);
		
	}

	public void openAccount(long id, String name, double deposit,String username) {
	
		
		BankAccountDTO account=new BankAccountDTO(id,name,deposit,username);
		dao.openAccount(account);
	}

	public void deposit(String username, double deposit) {
//		 if (accountMap.containsKey(id)) {
//			System.out.println("You have entered wrong id ,try again");
//		}
		BankAccountDTO acc=dao.getAccount(username);
		acc.setBalance(acc.getBalance()+deposit);
		dao.updateAcc(acc);
		
	}

	public void withdraw(String username, double withdraw) {
		BankAccountDTO acc=dao.getAccount(username);
		acc.setBalance(acc.getBalance()-withdraw);
		dao.updateAcc(acc);
		
	}

	public void listAccounts() {
		dao.getAllAccount();
		
	}
	
}


