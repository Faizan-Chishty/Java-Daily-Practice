package com.Strings;

import java.util.Arrays;

// split() method is used to seperate/split the string into multiple substring
/// by the delimiters.
public class String_split {
	public static void main(String[] args) {
		
		String str ="Faizanxyzchishty";
		String[]split=str.split("xyz");
		for (String string : split) {
			System.out.print(" "+string);
		}
		String str1="Faizan,Chsishty";
		String arr[]=str1.split(",");
		System.out.println(Arrays.toString(arr));
		
	}

}
