package com.MultiThreading;

// Created by Faizan on 10/10/2023
// This code demonstrates a deadlock situation in Java using two threads.
// In this exapmle,creating thread using anonymous class.
public class DeadLock_01 {

	public static void main(String[] args) {

		String s1 = "Faizan"; // Name of the first thread
		String s2 = "Ruksar"; // Name of the second thread
		// Create two threads that will cause a deadlock
		Thread t1 = new Thread() { // Anonymous inner class for Thread 1
			@Override
			public void run() {
				synchronized (s1) {
					System.out.println("Thread 1: Holding lock on String.class");
					try {
						Thread.sleep(100);
					} catch (Exception e) {
						e.printStackTrace();
					}
					System.out.println("Thread 1: Waiting for lock on Integer.class");
					synchronized (s2) {
						System.out.println("Thread 1: Acquired lock on Integer.class");
					}
				}
			}
		};

		Thread t2 = new Thread() { // Anonymous inner class for Thread 2
			@Override
			public void run() {
				synchronized (s2) {
					System.out.println("Thread 2: Holding lock on Integer.class");
					try {
						Thread.sleep(100);
					} catch (Exception e) {
						e.printStackTrace();
					}
					System.out.println("Thread 2: Waiting for lock on String.class");
					synchronized (s1) {
						System.out.println("Thread 2: Acquired lock on String.class");
					}
				}
			}
		};

		t1.start(); // Start the first thread
		t2.start(); // Start the second thread

	}

}
