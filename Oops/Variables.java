package com.Oops;
//🌟 Real-World Analogy

//Imagine a library 📚:
//
//Instance variables: Each book has its unique title and author.
//Static variable: The total number of books in the library.

public class Variables {
	static int a = 10; // static variables(inside class outside the method)
	int b = 101; // instance varibales (inside class outside the method)

	public static void main(String[] args) {
		int c = 102;// local variable (inside class inside method)

		System.out.println(Variables.a);// calling static variable by class name

		Variables var = new Variables();// creating object for calling or printing instance varibles
		System.out.println(var.b);

		System.out.println(c);// local varible direct printing
	}

}
