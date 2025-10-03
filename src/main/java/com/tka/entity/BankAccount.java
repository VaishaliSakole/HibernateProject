package com.tka.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="bank_account")
public class BankAccount {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	
	
	@Column(unique=true,nullable=false)
	private String accountNumber;
	
	@Column(nullable=false)
	private String accountHolderName;
	
	private double balence;
	
	@Column(nullable=false)
	private String accountType;
	@Column(nullable=false)
	private String createAt;
	@Column(nullable=false)
	private String branch;
	@Column(nullable=false)
	private String ifscCode;

	public BankAccount() {
		super();
	}

	public BankAccount(int id, String accountNumber, String accountHolderName, double balence, String accountType,
			String createAt, String branch, String ifscCode) {
		super();
		this.id = id;
		this.accountNumber = accountNumber;
		this.accountHolderName = accountHolderName;
		this.balence = balence;
		this.accountType = accountType;
		this.createAt = createAt;
		this.branch = branch;
		this.ifscCode = ifscCode;
	}

	public BankAccount(String accountNumber, String accountHolderName, double balence, String accountType,
			String createAt, String branch, String ifscCode) {
		super();
		this.accountNumber = accountNumber;
		this.accountHolderName = accountHolderName;
		this.balence = balence;
		this.accountType = accountType;
		this.createAt = createAt;
		this.branch = branch;
		this.ifscCode = ifscCode;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public String getAccountHolderName() {
		return accountHolderName;
	}

	public void setAccountHolderName(String accountHolderName) {
		this.accountHolderName = accountHolderName;
	}

	public double getBalence() {
		return balence;
	}

	public void setBalence(double balence) {
		this.balence = balence;
	}

	public String getAccountType() {
		return accountType;
	}

	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}

	public String getCreateAt() {
		return createAt;
	}

	public void setCreateAt(String createAt) {
		this.createAt = createAt;
	}

	public String getBranch() {
		return branch;
	}

	public void setBranch(String branch) {
		this.branch = branch;
	}

	public String getIfscCode() {
		return ifscCode;
	}

	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}
//
//
//	public void display() {
//		System.out.println("-----------------------------------------------------------");
//		System.out.println("ID:"+id);
//		System.out.println("AccountNumber:"+accountNumber);
//		System.out.println("AccountNumber:"+accountNumber);
//		System.out.println("accountHolderName:"+accountHolderName);
//		System.out.println(" balence:"+ balence);
//		System.out.println("accountType:"+accountType);
//		System.out.println("createAt:"+createAt);
//		System.out.println(" ifscCode:"+ ifscCode);
	
	
	public void display() {
		System.out.printf("%-4s %-14s %-12s %-10s %-12s %-12s %-10s%n",
		        "ID", "Account Number", "Holder Name", "Balance", "Account Type", "Created At", "IFSC");
		System.out.println("--------------------------------------------------------------------------------");
	    // Print one row of account details using printf formatting
	    System.out.printf("%-4d %-14s %-12s %-10.2f %-12s %-12s %-10s%n",
	            id, accountNumber, accountHolderName, balence,
	            accountType, createAt, ifscCode);
	
//		
//		
	
	}}



