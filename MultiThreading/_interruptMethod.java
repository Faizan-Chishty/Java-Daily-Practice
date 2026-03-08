package com.MultiThreading;
// The interrupt method in Java is used to interrupt a thread that is currently in a waiting, sleeping,  state.

// When a thread is interrupted, it will throw an InterruptedException if it is currently blocked in a method that can be interrupted, such as sleep() or wait().
// The interrupt method is a non-static method of the Thread class and can be used to signal a thread to stop its execution.

public class _interruptMethod extends Thread {

	@Override
	public void run() {
		try {
			for (int i = 1; i <= 5; i++) {
				System.out.println(i);
				Thread.sleep(1000); // Sleep for 1 second
			}
		} catch (InterruptedException e) {
			System.out.println(e);
		}
		System.out.println("Child thread finished execution.");
	}

	public static void main(String[] args) throws InterruptedException {
		_interruptMethod thread = new _interruptMethod();
		thread.start(); // Start the child thread
		thread.interrupt(); // Interrupt the child thread
	}

}
