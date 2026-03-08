package com.Oops;
// Constructor is a special method in java
// Constructor is used to initialize instance variable
// Constructor does not have any return type
// Constructor name should be same as class name 
//== Constructor are divide into two types
// 1] Zero Paratmeterized Constrctor
// 2] Parameterized Constructor
public class Constructor_01 {
	
	// Zero Parameterzied Constructor
	
	Constructor_01(){
		System.out.println("Hello");
	}
	
	// Parameterzied Constructor 
	
	Constructor_01 (String s,int a){
		System.out.println(s+a);
//		System.out.println(f);
	}
	public static void main(String[] args) {
     Constructor_01 cn = new Constructor_01();
     Constructor_01 cn2 = new Constructor_01("Faizan" +" ",10);
     
	}

}
