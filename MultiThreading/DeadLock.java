package com.MultiThreading;

public class DeadLock extends Thread {
	private static final String s1 = "Faizan";// Name of the thread
	private static final String s2 = "Ruksar";// Name of the second thread

	public void run() {
		synchronized (s1) { // Synchronize on the first string
			System.out.println(s1 + " locked by " + Thread.currentThread().getName());
			try {
				Thread.sleep(1000); // Sleep for 1 second
			} catch (InterruptedException e) {
				System.out.println(e);
			}
			synchronized (s2) { // Synchronize on the second string
				System.out.println(s2 + " locked by " + Thread.currentThread().getName());
			}
		}

		synchronized (s2) { // Synchronize on the second string
			System.out.println(s2 + " locked by " + Thread.currentThread().getName());
			try {
				Thread.sleep(1000); // Sleep for 1 second
			} catch (InterruptedException e) {
				System.out.println(e);
			}
			synchronized (s1) { // Synchronize on the first string
				System.out.println(s1 + " locked by " + Thread.currentThread().getName());
			}
		}
	}

	public static void main(String[] args) {
		DeadLock d1 = new DeadLock();// Create first thread
		Thread t1 = new Thread(d1); // Create a thread object for the first thread
		DeadLock d2 = new DeadLock(); // Create second thread
		Thread t2 = new Thread(d2); // Create a thread object for the second thread
		t1.setName("Faizan"); // Set name for the first thread
		t2.setName("Ruksar"); // Set name for the second thread

		t1.start(); // Start the first thread
		t2.start(); // Start the second thread
	}
}
