package com.Oops;

import java.util.Scanner;

class Chishty implements Client {
	String name;
	double salary;

	public void input() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a employee name :");
		name = sc.nextLine();

		System.out.println("Enter a salary :");
		salary = sc.nextDouble();
	}

	public void output() {
		System.out.println(name + " " + salary);
	}

	public static void main(String[] args) {
		Chishty c = new Chishty();
		c.input();
		c.output();
	}

}
