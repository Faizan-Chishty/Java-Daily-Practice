package com.BufferedReader;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class CheckEvenOrOdd {

	public static void main(String[] args) throws Exception {

		InputStreamReader isr = new InputStreamReader(System.in);
		BufferedReader br = new BufferedReader(isr);
		System.out.print("Enter a Number :");
		String str = br.readLine();
		int x = Integer.parseInt(str);

		if (x % 2 == 0)
			System.out.println("Given Number is Even Number");
		else
			System.out.println("Given Number is Odd Number");
	}

}
