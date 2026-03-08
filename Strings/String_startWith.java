package com.Strings;
// it is used to check given string is starting with particular char()or not.

public class String_startWith {
	public static void main(String[] args) {
		String str ="Faizan";
		System.out.println(str.startsWith("F")); // true
		System.out.println(str.startsWith("Fai")); // true
		System.out.println(str.startsWith("z"));   // false
		System.out.println(str.startsWith("Faizan"));//true
	}

}
