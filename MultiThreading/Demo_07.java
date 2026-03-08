package com.MultiThreading;

// Creating multiple threads for multiple task

public class Demo_07 implements Runnable {
	// -> By implementing Runnable interface, we can create a thread by overriding
	// run() method
	public void run() {
		System.out.println("task 1st");
	}

	public void run2() {
		System.out.println("task 2nd");
	}

	public void run3() {
		System.out.println("task 3rd");
	}

	public void run4() {
		System.out.println("task 4th");
	}

	public static void main(String[] args) {
		Demo_07 d = new Demo_07();
		Thread t1 = new Thread(d);
		Thread t2 = new Thread(d::run2); // Using method reference for the second task
		Thread t3 = new Thread(d::run3); // Using method reference for the third task
		Thread t4 = new Thread(d::run4); // Using method reference for the fourth task
		// Starting the threads
		t1.start();
		t2.start();
		t3.start();
		t4.start();
	}

}
