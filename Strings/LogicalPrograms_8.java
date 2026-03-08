package com.Strings;

import java.util.Arrays;

// Write a java Program to find tha given Two Strings are Anagram or Not.

// Anagram :- The Two Strings Contain same charcter but different sentences
  // Ex :- Army & Mary ,Listen & Silent 

// When we sort characters in correct Form  like a,b,c,d,e,f...z then both characetrs gives same sentences.

public class LogicalPrograms_8 {
	public static void main(String[] args) {
		String str1="listen";
		String str2="silent";
		
		// eilnst
		// eilnst
		
		char[] char1 = str1.toCharArray();
		char[] char2 = str2.toCharArray();
		
		Arrays.sort(char1);
		Arrays.sort(char2);	
		if(Arrays.equals(char1, char2)) {
			System.out.println("This is an Anagram...");
	     }
		else {
			System.out.println("This is not Anagram..");
		}
	  }
	}
	



	
