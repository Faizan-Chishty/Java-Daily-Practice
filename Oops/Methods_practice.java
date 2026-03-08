package com.Oops;

import java.util.Scanner;

public class Methods_practice {
	int a, b;
	int add, sub, multi, div, rem;
	Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		Methods_practice mvp = new Methods_practice();
		mvp.input();
		mvp.process();
		mvp.output();
	}

	void input() {
		System.out.println("Enter any two number :");
		a=sc.nextInt();
		b=sc.nextInt();

	}

	void process() {
		add = a + b;
		sub = a - b;
		multi = a * b;
		div = a / b;
		rem = a % b;

	}

	void output() {
		System.out.println(add);
		System.out.println(sub);
		System.out.println(multi);
		System.out.println(div);
		System.out.println(rem);
	}
}
