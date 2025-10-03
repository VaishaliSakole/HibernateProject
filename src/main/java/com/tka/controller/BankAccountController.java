package com.tka.controller;


		// TODO Auto-generated method stub
		import java.util.List;
		import java.util.Scanner;

		import com.tka.entity.BankAccount;
		import com.tka.service.BankAccountService;
		import com.tka.utility.BankAccountUtility;

		public class BankAccountController {

			public static void main(String[] args) {
				Scanner sc = new Scanner(System.in);
				BankAccountService service = new BankAccountService();
				BankAccountUtility utility = new BankAccountUtility();
				BankAccount bc = null;
				boolean isContinue = true;
				int id = 0;
				String msg = "";
				System.out.println("--------------Bank Account Management System-------------");
				do {
					System.out.println("===========================================================================");
					System.out.println("1. To create new accou"
							+ ""
							+ "nt.");
					System.out.println("2. Show Account.");
					System.out.println("3. Delete Account.");
					System.out.println("4. Update Account details.");
					System.out.println("5. To see Multiple Accounts.");
					System.out.println("6. To see all Accounts.");
					System.out.println("7. To see all Accounts in order.");
					System.out.println("8. To see specific accounts.");
					System.out.println("9. To see specific accounts using number..");
					System.out.println("10. To see limited records from bottom.");
					System.out.println("11. To see specific columns.");
					System.out.println("12. To see single column.");
					System.out.println("13. filtering data.");
					System.out.println("14. task.");
					System.out.println("0. Exit.");
					System.out.println("---------------------------------------------------------");
					System.out.println("PRESS ANY ONE OPTION: ");
					int choice = sc.nextInt();
					System.out.println("========================================================================");
					switch (choice) {
					case 1:
						BankAccount bankAccount = utility.takeAccountDetail();
						msg = service.createAccount(bankAccount);
						System.out.println(msg);
						break;
						
					case 2:
						try {
							System.out.print("Enter the id of account which u want to see : ");
							id = sc.nextInt();
						} catch (Exception e) {
							// e.printStackTrace();
							System.out.println("Enter valid ID.");
						}
						bc = service.showAccounts(id);
						bc.display();
						break;
						
					case 3:
						try {
							System.out.print("Enter the id of account which u want to delete : ");
							id = sc.nextInt();
						} catch (Exception e) {
							e.printStackTrace();
							System.out.println("Enter valid ID.");
						}
						msg = service.deleteAccount(id);
						System.out.println(msg);
						break;
						
					case 4:
						try {
							System.out.println("Enter id : ");
							id = sc.nextInt();
							sc.nextLine();
							System.out.println("Enter new name : ");
							String newName = sc.nextLine();
							System.out.println("Enter newBalance : ");
							double newBalance = sc.nextDouble();
							msg = service.updateAccount(id, newName, newBalance);
						} catch (Exception e) {
							e.printStackTrace();
							System.out.println("Enter valid ID.");
						}
						break;
						
					case 5:
						List<BankAccount> accounts = service.multipleIds();
						for (BankAccount bankAccount2 : accounts) {
							if (bankAccount2 != null) {
								bankAccount2.display();
							}
						}
						break;

					case 6:
						List<BankAccount> account = service.getAll();
						for (BankAccount bankAccount2 : account) {
							bankAccount2.display();
						}
						break;
						
					case 7:
						List<BankAccount> accending = service.getbyOrder();
						for (BankAccount bankAccount2 : accending) {
							bankAccount2.display();
						}
						break;

					case 8:
						List<BankAccount> specific = service.getPagination();
						for (BankAccount bankAccount2 : specific) {
							bankAccount2.display();
						}
						break;
						
					case 9:
						List<BankAccount> spec = service.getPaginationSpec();
						for (BankAccount bankAccount2 : spec) {
							bankAccount2.display();
						}
						break;
						
					case 10:
						List<BankAccount> btmSpec = service.getPaginationbtm();
						for (BankAccount bankAccount2 : btmSpec) {
							bankAccount2.display();
						}
						break;
						
					case 11:
						List<Object[]> SpecColms = service.getSpecColms();
						for (Object[] objects : SpecColms) {
							System.out.print(objects[0]+ "\t");
							System.out.println(objects[1]);
						}
						break;
						
					case 12:
						List<String> SingleColms = service.getSingleColm();
						for (String name : SingleColms) {
							System.out.println(name);
						}
						break;
						
					case 13:
						List<BankAccount> filter = service.filterData();
						for (BankAccount bankAccount1 : filter) {
							bankAccount1.display();
						}
						break;
						
					case 14:
						List<Object[]> task = service.task();
						for (Object[] objects : task) {
							System.out.print(objects[0]+ "\t");
							System.out.print(objects[1]+ "\t");
							System.out.println(objects[2]);
						}
						break;

					
						
					case 0:
						isContinue = false;
						break;
						
					default:
						System.out.println("Enter valid number.");
						break;
					}

				} while (isContinue);

				System.out.println("Terminated.........");

		

	}

}
