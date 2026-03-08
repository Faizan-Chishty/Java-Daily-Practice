package com.ConditionalStatement;
import java.util.Scanner;

public class IfElseLadder_02 {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		int exp=scanner.nextInt();
		
		
		
	if (exp>=0 && exp<=2) {
		System.out.println("Associate Engginer");
		
	
	}else if (exp>=3 && exp<=5) {
		System.out.println("Software Engginer");
	}else if (exp>=6 && exp<=8) {
		System.out.println("Sr. Software Engginer");
	}else if (exp>=9 && exp<=11) {
		System.out.println("Manager");
	}else {
		System.out.println(":>");
	}
		
	scanner.close();
	

	}

}
