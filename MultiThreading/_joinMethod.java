package com.MultiThreading;
// This class is a placeholder for the _joinMethod example.

// The join method in Java is used to pause the execution of the current thread until the thread on which it is called has completed its execution.
// The join method is a non-static method of the Thread class and can be used to synchronize the execution of threads.
// The join method can be useful in scenarios where we want to wait for a thread to complete its execution before proceeding with the next task.
// The join method can be called on a thread to block the current thread until the specified thread has finished executing.

public class _joinMethod implements Runnable {

	@Override
	public void run() {

		try {
			for (int i = 1; i <= 5; i++) {
				System.out.println("child thread " + i);
				Thread.sleep(1000); // Sleep for 1 second
			}
		} catch (InterruptedException e) {
			System.out.println(e);
		}
	}

	public static void main(String[] args) throws InterruptedException {

		_joinMethod jm = new _joinMethod();
		Thread t1 = new Thread(jm);
		t1.start(); // Start the child thread
		t1.join(); // Wait for the child thread to finish
		try {
			for (int i = 1; i <= 5; i++) {
				System.out.println("main thread" + i);
				Thread.sleep(1000); // Sleep for 1 second
			}
		} catch (InterruptedException e) {
			System.out.println(e);
		}

	}
}
