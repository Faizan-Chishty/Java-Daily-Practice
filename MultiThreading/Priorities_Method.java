package com.MultiThreading;

// Java program to demonstrate thread priorities

// Thread priorities are used to decide the order in which threads are scheduled for execution
// In Java, we can set the priority of a thread using the setPriority() method of the Thread class
// Thread priorities are represented by integers ranging from 1 to 10
// -> The default priority of a thread is 5
// -> The maximum priority is 10 and the minimum priority is 1
// The JVM does not guarantee that threads with higher priority will always execute before threads with lower priority
// However, it is generally expected that threads with higher priority will be scheduled for execution before threads with lower priority

public class Priorities_Method implements Runnable {
	public void run() {
		System.out.println(Thread.currentThread().getName() + " with priority " + Thread.currentThread().getPriority());
	}

	public static void main(String[] args) {
		Priorities_Method pm = new Priorities_Method();
		Thread t1 = new Thread(pm);
		Thread t2 = new Thread(pm);
		Thread t3 = new Thread(pm);
		Thread t4 = new Thread(pm);
		Thread t5 = new Thread(pm);

		t1.setPriority(Thread.MIN_PRIORITY); // Setting minimum priority (1)
		t2.setPriority(Thread.NORM_PRIORITY); // Setting normal priority (5)
		t3.setPriority(Thread.MAX_PRIORITY); // Setting maximum priority (10)
		t4.setPriority(7); // Setting custom priority
		t5.setPriority(3); // Setting custom priority	

		t1.start();
		t2.start();
		t3.start();
		t4.start();
		t5.start();
	}

}
