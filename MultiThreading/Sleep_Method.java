package com.MultiThreading;

// The sleep method is used to pause the execution of the current thread for a specified period of time.
// The sleep method is a static method of the Thread class and can be used to control the execution flow of threads.
// The sleep method can be useful in scenarios where we want to introduce a delay in the execution of a thread,
// such as in animations, simulations, or when waiting for a resource to become available.

public class Sleep_Method extends Thread {

	public void run() {
		for (int i = 1; i <= 5; i++) {
			{
				try {
					Thread.sleep(1000); // Sleep for 10 seconds
					// IMPORTANT NOTE : -> Thread.sleep() method is static method (means class level
					// method)if we do no extend the thread class or do not implement the Runnable
					// interface then also we can use this method
					System.out.println(i);
				} catch (Exception e) {
					System.out.println("Error: " + e.getMessage());
				}
			}
		}
	}

	public static void main(String[] args) {
		Sleep_Method thread = new Sleep_Method();
		thread.start(); // Start the thread

		Sleep_Method thread2 = new Sleep_Method();
		thread2.start(); // Start the thread

	}

}
