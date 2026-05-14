package com.encapsulation;

class BankAccount1{
	public String accountHolderName;
	public int accountNumber;
	public int balance;
	@Override
	public String toString() {
		return "BankAccount [accountHolderName=" + accountHolderName + ", accountNumber=" + accountNumber + ", balance="
				+ balance + "]";
	}
	public String getAccountHolderName() {
		return accountHolderName;
	}
	public void setAccountHolderName(String accountHolderName) {
		this.accountHolderName = accountHolderName;
	}
	public int getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(int accountNumber) {
		this.accountNumber = accountNumber;
	}
	public int getBalance() {
		return balance;
	}
	public void setBalance(int balance) {
		this.balance = balance;
	}
	
	
	
	
}

public class GoodbankAccount {
	public static void main(String[] args) {
		BankAccount1 b1 = new BankAccount1();
		b1.setAccountHolderName("VINAY");
		b1.setAccountNumber(12345);
		b1.setBalance(12345);
		
		System.out.println(b1.getAccountHolderName());
		System.out.println(b1);
	}

}
