package com.AssignmentBasicJavaPrograms;
import java.util.Scanner;
public class ReadDataFromKeyboard {

	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter FirstName :");
		String firstname=sc.next();
		
		System.out.println("Enter Lastname :");
		String lastname=sc.next();
		
		String Fullname=firstname+ ( " "+lastname);
		System.out.println("Fullname: "+Fullname);
		
		sc.close();
	}

}
