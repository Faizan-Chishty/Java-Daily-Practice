package com.Oops;

// 2 types of method
// non static(instance method)(instance method acccess both variables)
// Static method(static method access only static variable)
//🌟 Real-World Analogy
//Imagine a coffee machine ☕:
//
//Methods: brewCoffee(), addSugar(), dispenseWater().
//Instance variables: waterLevel, coffeeType (unique to each machine).
//Static method: getManufacturerInfo() (same for all machines).

public class Methods {
	int a = 10;
	static int b = 45;

	void Add() {
		System.out.println(a + b);

	}

	static void Sub() { /// void means no return type(not return any value)
		System.out.println(b);

	}

	public static void main(String[] args) {
		Methods.Sub();// calling static method by class name + method name
		Methods mt = new Methods();// creating new object for printing instance method(class name+referenced
									// varialble)
		mt.Add(); // (referenced variable+method name)

	}
}
