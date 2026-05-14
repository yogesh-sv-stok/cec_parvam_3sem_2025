package com.encapsulation;

class BankAccount1{
	public String accountHolderName;
	public int accountNumber;
	public int balance;
	
	
	
	public BankAccount1(String accountHolderName, int accountNumber, int balance) {
		super();
		this.accountHolderName = accountHolderName;
		this.accountNumber = accountNumber;
		this.balance = balance;
	}
	public void deposite(int amount) {
		if(amount<=0) {
			System.out.println("Amount should be greter than zero!!");
			return;
		}else {
			this.balance+=amount;
		}
	}
	public int withDraw(int amount) {
		if(amount<=0 || amount>balance) {
			System.out.println("INVALID!!");
			return 0;
		}else {
			this.balance-=amount;
			return amount;
		}
	}
	
	public void printDetails() {
		System.out.println("Holder name:"+this.accountHolderName);
		System.out.println("account number:"+this.accountNumber);
		System.out.println("balance:"+this.balance);
		
	}
	
	
	
	
	
}

public class GoodbankAccount {
	public static void main(String[] args) {
		BankAccount1 b1 = new BankAccount1("ABCD",1234,3456);
		b1.deposite(200);
		int res = b1.withDraw(1000);
		System.out.println("withdrwa amount is:"+res);
		b1.printDetails();
		
	}

}
