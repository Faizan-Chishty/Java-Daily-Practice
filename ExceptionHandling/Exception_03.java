package com.ExceptionHandling;

// Q) Write a Java program to create a method that takes an 
///    integer as a parameter and throws an exception if the number is odd.

public class Exception_03 {

	static void checkEvenNumbers(int number) throws Exception {
		if (number % 2 != 0) {
			throw new Exception("Error : " + number + "is odd");
		} else {
			System.out.println("The number " + number + " is Even");
		}
	}

	public static void main(String[] args) {
		try {
			checkEvenNumbers(10);
			checkEvenNumbers(7);
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

	}

}
