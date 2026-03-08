package com.Generics;
//TO overcome Demo Class Program that only accepts Integer type, we can use Generics in Java.

// Generics allow us to define a class or method with a placeholder for the type, which can be specified when the class or method is used.
// This allows for type safety and code reusability, as the same class or method can work with different types without needing to rewrite the code.
// Using Generics, we can create a class that can accept any type of object, not just Integer.
// also using Generics, we can create a method that can accept any type of object, not just Integer.

public class Demo_02<T> {
	T obj; // Generic type variable

	public void display(T obj) { // Method that accepts a generic type parameter
		System.out.println(obj); // Display the value of the generic type variable
	}

	public static void main(String[] args) {
		Demo_02<Object> d = new Demo_02<>(); // Creating an instance of the generic class
		d.display(10); // Calling the display method with an Integer argument
		d.display("Faizan"); // Calling the display method with a String argument
		d.display(10.5); // Calling the display method with a Double argument
		d.display(true); // Calling the display method with a Boolean argument
		System.out.println("Generics Demo Completed Successfully!"); // Print a success message

	}

}
