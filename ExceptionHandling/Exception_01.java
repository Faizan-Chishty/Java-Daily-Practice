package com.ExceptionHandling;

public class Exception_01 {
	public static void main(String args[]) {
		try {
			int result = divideNumbers(30, 0);
			System.out.println("Result :" + result);
		} catch (Exception e) {
			System.out.println("Error :" + e.getMessage());

		}
	}

	public static int divideNumbers(int dividend, int divisor) throws Exception {
		if (divisor == 0) {
			throw new Exception("Cannot divide by zero");
		}
		return dividend / divisor;
	}
}
