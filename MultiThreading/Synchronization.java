package com.MultiThreading;

// The Synchronization class demonstrates the use of synchronized methods to ensure thread safety when multiple threads access a shared resource.
// There are 2 ways to synchronize a method in Java:
// 1. By using the synchronized keyword in the method declaration.
// 2. By using synchronized blocks within the method.
// In this example, we will use the first method to synchronize the printNumber() method, which prints numbers from 1 to 5 along with the thread name.

public class Synchronization extends Thread {

	public synchronized void printNumber() {
		for (int i = 1; i <= 5; i++) {
			System.out.println(Thread.currentThread().getName() + " " + i); // Print the thread name and number
		}

		try {

			Thread.sleep(2000); // Sleep for 1 second
		} catch (InterruptedException e) {
			System.out.println(e);
		}
	}

	public void run() {

		printNumber(); // Call the synchronized method to print numbers
	}

	public static void main(String[] args) {
		// Create three threads that will access the synchronized method

		Synchronization synch = new Synchronization(); // Create first thread
		Thread t1 = new Thread(synch); // Create a thread object for the first thread
		Thread t2 = new Thread(synch); // Create a thread object for the second thread
		Thread t3 = new Thread(synch); // Create a thread object for the third thread
		t1.setName("Faizan-1"); // Set names for the threads
		t2.setName("Ruksar-2");
		t3.setName("Muskan-3");
		

		t1.start(); // Start the first thread
		t2.start(); // Start the second thread
		t3.start(); // Start the third thread

	}
}
