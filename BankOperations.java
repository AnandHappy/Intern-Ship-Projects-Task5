package com.task5;
import java.util.Scanner;

public class BankOperations {
	static Scanner sc=new Scanner(System.in);
	public static void main(String[] args) {
		while(true) {
		System.out.println("Welcome to Bank ...");
		System.out.println("Enter 1 to Deposit Money");
		System.out.println("Enter 2 to Withdraw Money");
		System.out.println("Enter 3 to Check Balance");
		System.out.println("Enter 4 to Exit::");
		
		System.out.println("Enter Your Choice:::");
		int choice=sc.nextInt();
		
		switch(choice) {
		case 1:{
			Account.depositAmount(sc);
			break;
		}
		case 2:{
			Account.withdrawAmount(sc);
			break;
		}
		case 3:{
			Account.checkBalance();
			break;
		}
		case 4:{
			System.out.println("Exiting from the Bank");
			break;
		}
		default:{
			System.out.println("Invalid Option Please Try Again..");
		}
		}
		}
		
		
	}

}
class Account{
	static int balance;
	
	public static void depositAmount(Scanner sc) {
		System.out.println("Enter the Amount ::");
		int amount=sc.nextInt();
		if(amount<100) {
			System.out.println("Minimum Deposit Amount Should be More Than 100..");
		}
		else {
		balance=balance+amount;
		System.out.println("Amount Deposited Successfully..");
		System.out.println("Your Updated Blance is:::"+balance);
		
		
		}
	}
	public static void withdrawAmount(Scanner sc) {
		System.out.println("Enter Amount to Withdraw...");
		int amount=sc.nextInt();
		if(amount<500) {
			System.out.println("Minimum Withdraw Amount Should be more than 500.. ");
		}
		else {
			balance=balance-amount;
			System.out.println("Money Withdraw Done..");
			System.out.println("Your Remaining Blance is:::"+balance);
		}
	}
	public static void checkBalance() {
		System.out.println("Your Current Balance is:::"+balance);
		
	}
}

