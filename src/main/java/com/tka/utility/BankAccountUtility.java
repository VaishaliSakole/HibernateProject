package com.tka.utility;

import java.util.Scanner;

import com.tka.entity.BankAccount;

public class BankAccountUtility {

	
	Scanner scanner=new Scanner(System.in);
	public BankAccount takeAccountDetail() {
		System.out.println("enter account number");
		String accountNumber=scanner.nextLine();
		
		System.out.println("enter holder name");
		String accountHolderName=scanner.nextLine();
		
		System.out.println("enter balence");
		double accountBalance=scanner.nextDouble();
		scanner.nextLine();
		
		System.out.println("enter account type");
		String accountType=scanner.nextLine();
		
		System.out.println("enter created date");
		String createdAt=scanner.nextLine();
		
		System.out.println("enter branch");
		String branch=scanner.nextLine();
		
		System.out.println("enter ifsccode");
		String ifscCode=scanner.next();
		BankAccount bankAccount=new BankAccount(accountNumber,accountHolderName,accountBalance,accountType,createdAt,branch,ifscCode);
return bankAccount;

	
	}
}
