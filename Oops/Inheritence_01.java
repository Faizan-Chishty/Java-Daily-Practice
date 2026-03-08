package com.Oops;
//Inheritence means take one class mehthod or variable in another class 

// ineheritance is use for code reusability
// we does not create same data type and same name varibale in both classes

/// whenever we create child class object,then first it will execute parent class constructor
//  and then execute child class constrcutor

// Q) Why Parent class constructor execute first ?
// -> Child should be able to access parent class properties hence parent class constructor execute first

public class Inheritence_01 {

	public int fees;
	public String surname;

	void m1() {
		System.out.println("Inheritence_01 m1()method called");

	}
}
