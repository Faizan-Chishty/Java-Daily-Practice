package com.Oops;
// this Keyword : this keyword is used to intialize current class instance variable or object

// this keyword is perdefined keyword in java 

public class Constructor_02 {
	String name;
	double salary;

	public Constructor_02(String name, double salary) {
		this.name = name;
		this.salary = salary;
		System.out.println(this.name + "--" + this.salary);
	}

	public static void main(String[] args) {
		Constructor_02 cn = new Constructor_02("Faizan", 1500000.00);
		Constructor_02 cn2 = new Constructor_02("Chisthy", 124000.000);

	}

}
