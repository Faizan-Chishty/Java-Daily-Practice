package com.Strings;
// Write a java prgram to reverse a String.

public class LogicalPrograms_02 {
	public static void main(String[] args) {
		
		StringBuffer sbf =new StringBuffer("naziaf");
		System.out.println(sbf.reverse());
		
		System.out.println("====Another Way====");
		StringBuilder sbl =new StringBuilder("Faizan");
		System.out.println(sbl.reverse());
		
		System.out.println("=====Another Way=====");
		
		String str="Chishty";
		String rev ="";
		
		for(int i=str.length()-1;i>=0;i--) {
			rev=rev+str.charAt(i);
		}
		System.out.println(rev);
		
	}

}
