package com.MultiThreading;

// The `interrupted()` method can be used to check if the current thread has been interrupted then clear status .
// True become false and false become true.


// The `isInterrupted()` method can be used to check if the thread has been interrupted without clearing the interrupted status.

public class _inturruptedMethod extends Thread {

	@Override
	public void run() {
		System.out.println(Thread.interrupted()); // Check if the thread is interrupted
		System.out.println(Thread.currentThread().isInterrupted()); // Check if the current thread is interrupted
		try {
			for (int i = 1; i <= 5; i++) {
				System.out.println(i);
				Thread.sleep(1000); // Sleep for 1 second
			}
		} catch (InterruptedException e) {
			System.out.println("Thread was interrupted: " + e.getMessage());
		}
		System.out.println("Child thread finished execution.");
	}

	public static void main(String[] args) throws InterruptedException {
		_inturruptedMethod thread = new _inturruptedMethod();
		thread.start(); // Start the child thread
		thread.interrupt(); // Interrupt the child thread
	}

}
