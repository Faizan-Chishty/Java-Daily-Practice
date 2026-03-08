package com.MultiThreading;

class TotalEarnings extends Thread {

	int total = 0; // Initialize total earnings

	public void run() {
		synchronized (this) { // Synchronize on the TotalEarnings object
			for (int i = 1; i <= 10; i++) {
				total = total + 100; // Assuming each ticket costs 100
			}
			notify(); // Notify waiting threads that the calculation is done
		}
	}
}

public class MovieTicketApp {

	public static void main(String[] args) throws InterruptedException {

		TotalEarnings te = new TotalEarnings(); // Create an instance of TotalEarnings

		// System.out.println("Total earnings from ticket sales: " + te.total); // Print
		// the total earnings
		te.start(); // Start the thread to calculate total earnings
		// Wait for the thread to finish before accessing the total earnings value

		synchronized (te) { // Synchronize on the TotalEarnings object
			te.wait(); // Wait for the thread to finish
			System.out.println("Total earnings from ticket sales: " + te.total); // Print the total earnings
		}
	}
}
