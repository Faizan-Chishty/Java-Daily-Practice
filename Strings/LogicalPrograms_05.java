package com.Strings;
// Write a java Program to Find First Non Repeated Character in String.

public class LogicalPrograms_05 {
	public static void main(String[] args) {
		String str="AABCCBDVHERGIOERHGEARGCCCFFDYRDFE";
		for(int i=0;i<str.length();i++) {
		  int cnt=0;
		 for(int j=0;j<str.length();j++) {
			if(str.charAt(i)==str.charAt(j)) {
				cnt++;
			}	
		}
		if(cnt==1) {
			System.out.println(str.charAt(i));
		 break;	// When This break will remove then print all non repeated characters
		}
	  }
	}
}
