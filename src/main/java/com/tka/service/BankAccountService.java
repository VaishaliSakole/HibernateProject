package com.tka.service;

import java.util.List;

import com.tka.dao.BankAccountDao;
import com.tka.entity.BankAccount;

public class BankAccountService {
	BankAccountDao dao = new BankAccountDao();
	public String createAccount(BankAccount account) {
		String msg = dao.createAccount(account);

		return msg;
	}

	public BankAccount showAccounts(int id) {
		BankAccount bc = dao.showAccount(id);
		return bc;
	}

	public String deleteAccount(int id) {
		 String msg = dao.deleteAccount(id);
		 return msg;
	}

	public String updateAccount(int id, String newName, double newBalance) {
		String msg = dao.updateAccount(id, newName, newBalance);
		return msg;
	}

	public List<BankAccount> multipleIds() {
		List<BankAccount> bankAccount = dao.multipleIds();
		return bankAccount;
	}

	public List<BankAccount> getAll() {
		List<BankAccount> accounts = dao.getAll();
		return accounts;
	}

	public List<BankAccount> getbyOrder() {
		List<BankAccount> accounts = dao.getByOrder();
		return accounts;

	}

	public List<BankAccount> getPagination() {
		List<BankAccount> accounts = dao.getPagination();
		return accounts;
	}

	public List<BankAccount> getPaginationSpec() {
		List<BankAccount> accounts = dao.getPaginationSpec();
		return accounts;
	}

	public List<BankAccount> getPaginationbtm() {
		List<BankAccount> accounts = dao.getPaginationbtm();
		return accounts;
	}

	public List<Object[]> getSpecColms() {
		List<Object[]> accounts = dao.getSpecColms();
		return accounts;
	}

	public List<String> getSingleColm() {
		List<String> SingleColms = dao.getSingleColm();
		return SingleColms;
	}

	public List<BankAccount> filterData() {
		List<BankAccount> filter = dao.filterData();
		return filter;
	}

	public List<Object[]> task() {
		List<Object[]> task = dao.task();
		return task;
	}

}


