package com.bank.vr2project;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		BankController controller = new BankController();
		Scanner sc = new Scanner(System.in);
		AuthenticationDAO authentication=new AuthenticationDAO();
		String username=" ";
		String password=" ";
		UserDTO user=authentication.login(username,password);
		if(user==null) {
			System.out.println("Invalid credential");
			return;
		}
		int choice;
		do {
			choice=99;
			if(user.getRole().equals("admin")) {
				adminChoice(choice,controller,sc);

			}
			else {
				userOption(choice,controller,sc,username);
			}
		} while (choice != 4);
	}
	

	private static void userOption(int choice, BankController controller, Scanner sc,String username) {
		System.out.println("1.Show Account \n2.Deposit \n3.Withdraw \n4.Exist");
		System.out.println("Enter the Choice: ");
		choice = sc.nextInt();
		switch (choice) {
//		case 1:
//			Main.createAccount(controller, sc);
//			break;
			case 1:
			controller.showAccount(username);
			break;
		case 2:
			
			System.out.println("Enter deposit amount: ");
			controller.deposit(username,sc.nextDouble());;
			break;
		case 3:
			
			System.out.println("Enter the withdrawl amount: ");
			controller.withdraw(username,sc.nextDouble());
			break;
		case 4:
			System.out.println("Exiting the app");
			break;
		default:
			System.out.println("You have Entered Invalid Option");
		}
		
	}


	private static void adminChoice(int choice, BankController controller, Scanner sc) {
		System.out.println("1.Create Account \n2.View Account \n3.Sow all Account \n4.Delete Account \n5.Exist");
		System.out.println("Enter the choice: ");
		choice = sc.nextInt();
		switch(choice) {
		case 1:
			System.out.println("Create account");
			Main.createAccount(controller,sc);
			break;
		case 2:
			System.out.println("View account");
			Main.showAccount(controller,sc);
			break;
		case 3:
			System.out.println("Show all");
			controller.listAccounts();
			break;
		case 4:
			System.out.println("Close all");
			break;
		case 5:
			System.out.println("Existing the app");
			break;
		default:
			System.out.println("invalid choice");
		}
		
	}


	private static void showAccount(BankController controller, Scanner sc) {
		System.out.println("enter the username: ");
		String username=sc.nextLine();
		controller.showAccount(username);

	}

	private static void createAccount(BankController controller, Scanner sc) {
		//account number
		System.out.println("enter the id for Account: ");
		long id = sc.nextLong();
		sc.nextLine();
		if(id<0) {
			System.out.println("invalid account number,try again");
			System.out.println("enter the id for Account: ");
			id = sc.nextLong();
		    sc.nextLine();//consume the line,occupy the line
		}
		//name     
		System.out.println("enter the Account Holder Name: ");
		String name = sc.nextLine();

		if (name.matches("[a-zA-Z ]+")) {

			System.out.println(name);
		}
		else {
			System.out.println("Enter your name in string type");
			System.out.println("enter the Account Holder Name: ");
			name = sc.nextLine();
		}
		//deposit
		System.out.println("enter the Initial Deposit: ");
		double deposit = sc.nextDouble();
		sc.nextLine();
		System.out.println("Enter the unique username: ");
		String username=sc.nextLine();
		controller.openAccount(id, name, deposit,username);

	}
}
                         
