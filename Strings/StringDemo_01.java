package com.Strings;

public class StringDemo_01 {

	public static void main(String[] args) {
		String f1="Faizan";
		String f2="Faizan";
		
		if(f1==f2) {
			System.out.println("Both Same");
		}
		else {
			System.out.println("Not Same");
		}
		System.out.println("===================================");
		String f3=new String("Faizan");
		String f4=new String("Faizan");
		
		if(f3==f4) {
			System.out.println("Both Same");
		}
		else {
			System.out.println("Not Same");
		}
		
	}

}
