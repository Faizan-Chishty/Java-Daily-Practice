package com.Strings;
// endsWith() method is usedcto check given string is ending with particular char(s) or not.

public class String_endsWith {
	public static void main(String[] args) {
		String str ="Faizan";
		System.out.println(str.endsWith("n"));//true
		System.out.println(str.endsWith("zan"));// true
		System.out.println(str.endsWith("a"));//false
		System.out.println(str.endsWith("Faizan"));// true
	}

}
