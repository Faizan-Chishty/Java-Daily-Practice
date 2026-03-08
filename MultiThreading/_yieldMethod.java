package com.MultiThreading;

// The yield method in Java is a static method of the Thread class that allows a thread to temporarily pause its execution and give other threads a chance to run.

// which is used to hint the thread scheduler that the current thread is willing to yield its current use of the CPU.
// The yield method allows other threads to execute, but it does not guarantee that the current thread will be paused immediately.

public class _yieldMethod implements Runnable {
	public void run() {
		for (int i = 1; i <= 5; i++) {
			System.out.println(Thread.currentThread().getName() + " " + i);
			// Yielding the current thread
			Thread.yield(); // This will allow other threads to execute
		}
	}

	public static void main(String[] args) {
		_yieldMethod ym = new _yieldMethod();
		Thread t1 = new Thread(ym, "Thread-1");
		Thread t2 = new Thread(ym, "Thread-2");
		Thread t3 = new Thread(ym, "Thread-3");
		Thread t4 = new Thread(ym, "Thread-4");
		Thread t5 = new Thread(ym, "Thread-5");
		// Starting the threads

		t1.start();
		t2.start();
		t3.start();
		t4.start();
		t5.start();
	}

}
