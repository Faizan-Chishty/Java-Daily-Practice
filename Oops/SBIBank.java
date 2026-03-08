package com.Oops;
// Program of Method Overriding
class RBIBank {
	boolean checkEligibilty(int age) {
		if (age >= 18) {
			return true;
		} else {
			return false;
		}
	}

	double homeloanRI() {
		return 10.85;
	}

	double PersonalLoanRI() {
		return 11.65;
	}
}

public class SBIBank extends RBIBank {
	// Overriding parent method to give my own logic(rate of interest)
	double homeloanRI() {
		return 32.45;
	}

	public String applyHomeLoan() {
		boolean status = checkEligibilty(22); // calling Parent class method
		if (status) {
			double homeloanRI = homeloanRI();//calling our own(child)method
			String msg = "Your Loan was Approved by RBI : " + homeloanRI;
			return msg;
		} else {
			return "You are not eligible";

		}
	}

	public static void main(String[] args) {
		SBIBank sbi = new SBIBank();
		sbi.applyHomeLoan();
		System.out.println(sbi.applyHomeLoan());
		
	}
}
