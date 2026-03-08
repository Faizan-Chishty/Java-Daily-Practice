package com.MultiThreading;



// Crating multiple threads for single task

public class Demo_06 implements Runnable {
	//-> By implementing Runnable interface, we can create a thread by overriding run() method
	public void run() {
		System.out.println("task 1st");
	}
	public static void main(String[] args) {
		Demo_06 d = new Demo_06();
		Thread t1 = new Thread(d);
		Thread t2 = new Thread(d);
		t1.start();
		t2.start();
	}

		//-> In this example, we are creating two threads for the same task
}
