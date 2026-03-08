package com.Recursion;

public class Demo {
	public static void main(String[] args) {

		// This is a simple recursive method to calculate the sum of first n natural
		// numbers.

		// The method is static, so it can be called without creating an object of the
		// class.
		Demo.sum(10); // Call the static method sum with 10 as an argument
		System.out.println("Sum of first 10 natural numbers is: " + Demo.sum(10));

	}

	static int sum(int n) {
		if (n > 0) {
			return n + sum(n - 1);
		} else {
			return 0;
		}
	}
}
