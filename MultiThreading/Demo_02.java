package com.MultiThreading;

//-> In Java we can create Thread in 2 ways
// 
//1) By extending Thread class
//
//2) By Implementing Runnable interface

//Java program to create user defined thread using Thread class

public class Demo_02 extends Thread {
	//-> By extending Thread class, we can create a thread by overriding run() method
	public void run() {
		System.out.println("run()method called :");
	}
 
	public static void main(String[] args) {
		Demo_02 d = new Demo_02();
		Thread t = new Thread(d);
		t.start();
	}
}
