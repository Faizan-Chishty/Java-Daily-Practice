package com.Exam;

// Write a java program to print sum of first 100 numbers using recursion.

public class Question_03 {
	
	public static void main(String[] args) {
		int n = 10; // Define the number up to which we want to sum
		int sum = sumOfNumbers(n); // Call the recursive function
		System.out.println("Sum of first " + n + " numbers is: " + sum); // Print the result
	}

	// Recursive function to calculate the sum of first n natural numbers
	public static int sumOfNumbers(int n) {
		if (n == 0) { // Base case: if n is 0, return 0
			return 0;
		} else {
			return n + sumOfNumbers(n - 1); // Recursive case: n + sum of numbers up to n-1
		}
	}

}
