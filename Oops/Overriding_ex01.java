package com.Oops;

public class Overriding_ex01 {
	void move() {
		System.out.println("Dog is running");
	}

	void eat() {
		System.out.println("Dog is eating beef");

	}

}

class Dog extends Overriding_ex01 {
	void move() {
		System.out.println("Dog is Braking");
	}

	public static void main(String[] args) {
		Dog dog = new Dog();
		dog.eat();
		dog.move();
	}
}
