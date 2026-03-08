package com.MultiThreading;

//Java program to start mutliple threads to perform same activity

public class Demo_05 implements Runnable {
	@Override
	public void run() {
		System.out.println("run () method Started.." + Thread.currentThread().getName());
		try {
			Thread.sleep(10000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("run () method ended..." + Thread.currentThread().getName());
	}

	public static void main(String[] args) {
		Demo_05 d5 = new Demo_05();

		Thread t1 = new Thread(d5);
		t1.setPriority(Thread.MAX_PRIORITY);
		t1.setName("Thread 1");

		Thread t2 = new Thread(d5);
		t2.setPriority(Thread.NORM_PRIORITY);
		t2.setName("Thread 2");

		Thread t3 = new Thread(d5);
		t3.setPriority(Thread.MIN_PRIORITY);
		t3.setName("Thread 3");

		t1.start();
		t2.start();
		t3.start();
		// faizan sarwar chishty 
		
		
		
		

	}

}
