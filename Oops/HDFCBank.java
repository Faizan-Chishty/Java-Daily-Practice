package com.Oops;

public class HDFCBank implements Bank {

	public void moneytransfer() {
		System.out.println("Succesfully 1st interface will be created");
	}

	public void balancecheck() {
		System.out.println("Succsessfully 2nd interface will be created");

	}

	public static void main(String[] args) {
		HDFCBank hdfc = new HDFCBank();
		hdfc.balancecheck();
		hdfc.moneytransfer();
	}
}
