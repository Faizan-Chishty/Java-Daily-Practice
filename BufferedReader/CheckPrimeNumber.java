package com.BufferedReader;

import java.io.BufferedReader;
import java.io.InputStreamReader;

// Write a Java program to check whether a number is prime or not using BufferedReader
// The number is divisible by 1 and itself only is called a prime number.
// Example:2 is a prime number because it is only divisible by 1 and 2.
// 3 is a prime number because it is only divisible by 1 and 3.
// 4 is not a prime number because it is divisible by 1, 2, and 4.

public class CheckPrimeNumber {

	public static void main(String[] args) throws Exception {
		InputStreamReader isr = new InputStreamReader(System.in);
		BufferedReader br = new BufferedReader(isr);
		System.out.println("Enter the Value ");

		String str = br.readLine();
		int count = 0;
		int num = Integer.parseInt(str);
 
		for (int i = 1; i <= num; i++) {
			if (num % i == 0) {

				count++;
			}

		}
 		// A prime number has exactly two divisors: 1 and itself
		if (count == 2) {
			System.out.println(num + " is a prime number");
		} else {
			System.out.println(num + " is not a prime number");
		}

	}

}
