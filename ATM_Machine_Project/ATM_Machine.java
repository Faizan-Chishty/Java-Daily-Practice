package com.ATM_Machine_Project;

import java.util.Scanner;

// Basic ATM machine project using classes and objects only;

class ATM {
	// instance variable
	int pin;
	double Balance;
	int option;

	public void checkPin() {
		System.out.println("Enter your PIN: ");
		Scanner sc = new Scanner(System.in);
		int enterdpin = sc.nextInt();
		if (enterdpin == 2609) {
			System.out.println("PIN entered successfully");
			menu();
		} else {
			System.out.println("Invalid PIN..Please Renter a valid PIN");
			checkPin();
		}
		sc.close();
	}

	public void menu() {
		System.out.println("Enter Your Choice: ");
		System.out.println("1. Check A/C Balance: ");
		System.out.println("2. Withdraw Money: ");
		System.out.println("3. Deposite Money: ");
		System.out.println("4. Exit: ");
		Scanner sc = new Scanner(System.in);
		int opt = sc.nextInt();

		if (opt == 1) {
			checkBalance();
		} else if (opt == 2) {
			withdrawMoney();
		} else if (opt == 3) {
			depositeMoney();
		} else if (opt == 4) {
			System.out.println("Thank You For Using ATM Machine..Have a Great Day :)");
		} else {
			System.out.println("Oopss....Enter a Valid Choice: ");

		}
		sc.close();
	}

	public void checkBalance() {
		System.out.println("Balance :" + Balance);
		menu();

	}

	public void withdrawMoney() {
		System.out.println("Enter amount :");
		Scanner sc = new Scanner(System.in);
		double amount = sc.nextDouble();
		if (amount > Balance) {
			System.out.println("Insufficient Balance :");
		} else {
			Balance = Balance - amount;
			System.out.println("Money Withdrawn Successfully... :");

		}
		menu();
		sc.close();
	}

	public void depositeMoney() {
		System.out.println("Enter Amount For Deposite Money :");
		Scanner sc = new Scanner(System.in);
		double amount = sc.nextDouble();
		Balance = Balance + amount;
		System.out.println("Money Deposited Successfully....");
		menu();
		sc.close();
	}
}

public class ATM_Machine {
	public static void main(String[] args) {
		ATM atm = new ATM();
		atm.checkPin();

	}
}
