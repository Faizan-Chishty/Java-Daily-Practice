package com.Oops;
// Overloading means same name with different parameter in same class is called as method overloading
// When methods are performing same operation then we should give same name it wil improve code readability.

public class Overloading {
	
	
		void add (int a ,int b) {
			System.out.println("Addition ="+(a+b));
		}
		void add(int c,int f ,int g ) {
			System.out.println("Addition ="+(c+f+g));

		}
	
	public static void main(String[] args) {
		Overloading ov =new Overloading();
		ov.add(21, 232);
		ov.add(32, 0424, 342);
		
	}

}
