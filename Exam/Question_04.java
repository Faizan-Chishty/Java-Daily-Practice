package com.Exam;

// Write a java program to print fibonacci series.
// Every next number is the sum of previous two numbers.
// The series starts with 0 and 1.
// The first 10 numbers in the series are: 0, 1, 1, 2, 3, 5, 8, 13, 21, 34
// Example 0+1 = 1, 1+1 = 2, 1+2 = 3, 2+3 = 5, 3+5 = 8, 5+8 = 13, 8+13 = 21, 13+21 = 34, 21+34 = 55, 34+55 = 89
public class Question_04 {

	public static void main(String[] args) {
		int firstNumber = 0; // First number in the Fibonacci series
		int secondNumber = 1; // Second number in the Fibonacci series
		int nextNumber = 0; // Variable to hold the next number in the series

		for (int i = 1; i <= 10; i++) { // Loop to generate the first 10 Fibonacci numbers
			System.out.print(nextNumber + " "); // Print the first number in the series
			nextNumber = secondNumber + firstNumber; // Calculate the next number in the series
			firstNumber = secondNumber; // Update the second number to the first number
			secondNumber = nextNumber; // Update the first number to the next number

		}

	}

}
