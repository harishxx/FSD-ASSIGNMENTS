package com;

public class BankAccount {
	private int accountNumber;
    private int balance;
	
	public void setAccountNumber(int accountNumber) {
		this.accountNumber = accountNumber;
	}
	public void setBalance(int balance) {
		if(balance>=0) {
			this.balance = balance;
		}else {
			this.balance=0;
		}
	}
	public int getBalance() {
		return balance;
	}

}
