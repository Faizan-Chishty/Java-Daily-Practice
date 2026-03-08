package com.Strings;

// Write a java Porgram to Comapre two Strings. 

public class LogicalPrograms_07 {
	public static void main(String[] args) {
		String s1 = "Faizan";
		String s2 = new String("Faizan");

		if (s1.equals(s2)) { /// This method is used to check the content between strings.
			System.out.println("True");
		} else {
			System.out.println("False");
		}
		if (s1 == s2) { /// This method is used to check address of the string
			System.out.println("True");
		} else {
			System.out.println("False");
		}
	}
	// listen
	// eilnst
	// silent
	// eilnst

}
