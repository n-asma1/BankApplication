package com.bank.vr2project;

public class BankAccountDTO {

		private long accountId;
		private String accountHolderName;
		private double balance;
		private String username;
		public BankAccountDTO(long accountId, String accountHolderName, double balance, String username) {
			super();
			this.accountId = accountId;
			this.accountHolderName = accountHolderName;
			this.balance = balance;
			this.username = username;
		}
		public long getAccountId() {
			return accountId;
		}
		public void setAccountId(long accountId) {
			this.accountId = accountId;
		}
		public String getAccountHolderName() {
			return accountHolderName;
		}
		public void setAccountHolderName(String accountHolderName) {
			this.accountHolderName = accountHolderName;
		}
		public double getBalance() {
			return balance;
		}
		public void setBalance(double balance) {
			this.balance = balance;
		}
		public String getUsername() {
			return username;
		}
		public void setUsername(String username) {
			this.username = username;
		}
		@Override
		public String toString() {
			return "BankAccountDTO [accountId=" + accountId + ", accountHolderName=" + accountHolderName + ", balance="
					+ balance + ", username=" + username + "]";
		}
		
}