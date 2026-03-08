package com.Strings;

import java.util.Scanner;

// Write a java Prgram to count all characters in String.

public class LogicalPrograms_06 {
	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter a sentences :");
		String sentences=sc.nextLine();

		int count =0;
		
		    for(int i=0;i<sentences.length();i++) {
			if(sentences.charAt(i)!=' ') {
				count++;
			}
		}
		System.out.println(count);
		sc.close();
	}

}
