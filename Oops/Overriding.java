package com.Oops;

// Overriding means same method name with different parameter in two different classes(parent class as well as child class)
// Writing the same method in the parent class as well as child class is called as overriding 
// When to use override :> when we don't want parent method implementation then we use our own logic to execute/ i want to execute my own logic not parent logic hence we use override
public class Overriding {
	void m1() {
		System.out.println("Parent class :: m1():: called");
	}
}

 class Over extends Overriding {
	void m1() {
		System.out.println("Child class :: m1():: called");
	}

	public static void main(String[] args) {
		Over or = new Over();
		or.m1();
	}
}
