package com.Oops;

// Class & Objects

// Write a method which will give Person object with data

public class Excersice_06 {

	Person getPerson() {
		Person p = new Person();
		p.age = 39;
		p.id = 54;
		p.name = "Fuck U";
		return p;
	}

	public static void main(String[] args) {
		Excersice_06 exs = new Excersice_06();
		Person pr = exs.getPerson();
		System.out.println(pr.age + " " + " " + pr.id + " " + " " + pr.name);

	}

}

class Person {
	int id;
	int age;
	String name;
	
}