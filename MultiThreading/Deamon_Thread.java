package com.MultiThreading;

//Java program to demonstrate daemon threads
//A daemon thread is a low priority thread that runs in the background to perform
//tasks such as garbage collection, memory management, etc.
//Daemon threads are terminated when all user threads finish their execution
//In Java, we can create a daemon thread by using the setDaemon() method of the Thread class
//A daemon thread is a thread that does not prevent the JVM from exiting when the program finishes
//-> Daemon threads are used for background tasks that do not require user interaction
//-> Daemon threads are typically used for tasks such as garbage collection, memory management, etc.

public class Deamon_Thread implements Runnable {
	public void run() {

		if (Thread.currentThread().isDaemon()) {
			System.out.println("This is a daemon thread");
		} else {
			System.out.println("This is not a daemon thread");
		}
	}

	public static void main(String[] args) {

		Deamon_Thread dt = new Deamon_Thread();
		Thread t = new Thread(dt);
		// Setting the thread as daemon
		t.setDaemon(true); // This will set the thread as a daemon thread
		// Note: If we do not set the thread as a daemon thread, it will be a user thread
		// -> By default, the daemon thread is false
		// -> We can set the daemon thread to true using setDaemon() method
		t.start(); // Starting the thread
	}
}
