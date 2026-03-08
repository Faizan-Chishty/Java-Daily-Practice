package com.Oops;
// Constructor Overloading 
// Writing more than one constructor with different parameter 
// is called constructor overloading

public class Constructor_03 {
	// Constructor Overloading examples
	Constructor_03(String name){
		System.out.println(name);
	}
	Constructor_03(String name,int age){
		System.out.println(name+" "+age);
		
	}
	Constructor_03(String name,int age,int id){
		System.out.println(name+" "+age+" "+id);
		
	}
	public static void main(String[] args) {
		Constructor_03 cnt =new Constructor_03("Faizan");
		Constructor_03 cnt1 = new Constructor_03("Faizan",22);
		Constructor_03 cnt2 = new Constructor_03("Chishty",22,101);
	}
}
