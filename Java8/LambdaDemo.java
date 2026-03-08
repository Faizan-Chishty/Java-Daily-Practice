package com.Java8;

// Lamda isv a anonymous funtion to works with only functional interface

// Using lamda function to implement functional interface 

// functional interface means that interface having only one abstract method is called 
//     functional interface :: p.s fnctional interface have only one abstract method and 
// contain n number of deafault and static method

public class LambdaDemo {

	public static void main(String[] args) {

		FuntionalDemo demo = () -> System.out.println("Hello from Lamda Function");

		demo.sayHello(); // Hello from Lamda Function

	}

}
