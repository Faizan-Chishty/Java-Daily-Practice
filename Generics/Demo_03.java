package com.Generics;

// This Java program demonstrates the use of Generics to create a class that can accept two different types of objects.
// Generics allow us to define a class with type parameters, enabling type safety and code reusability.
// In this example, we create a class `Demo_03` that accepts two generic type parameters, T1 and T2.
// The class has a constructor that initializes these type parameters and a method to print their values.
// The main method creates instances of the class with different type arguments and calls the print method to display the values.

public class Demo_03<T1, T2> {

	T1 obj1; // Generic type variables
	T2 obj2; // Generic type variables

	Demo_03(T1 obj1, T2 obj2) { // Constructor that accepts two generic type parameters
		this.obj1 = obj1; // Assigning the first generic type parameter to the instance variable
		this.obj2 = obj2; // Assigning the second generic type parameter to the instance variable
	}

	void print() { // Method to print the values of the generic type variables
		System.out.println("Object 1: " + obj1); // Display the value of the first generic type variable
		System.out.println("Object 2: " + obj2); // Display the value of the second generic type variable
	}

	public static void main(String[] args) {
		Demo_03<Integer, String> d1 = new Demo_03<>(10, "Faizan"); // Creating an instance of the generic class with
																	// Integer and String types
		d1.print(); // Calling the print method to display the values

		Demo_03<Double, Boolean> d2 = new Demo_03<>(10.5, true); // Creating another instance with Double and Boolean
																	// types
		d2.print(); // Calling the print method to display the values

		System.out.println("Generics Demo Completed Successfully!"); // Print a success message
	}
}
