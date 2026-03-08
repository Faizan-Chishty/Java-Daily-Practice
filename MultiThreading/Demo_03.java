package com.MultiThreading;
//-> In Java we can create Thread in 2 ways

//
//1) By extending Thread class
//
//2) By Implementing Runnable interface

//Java program to create the thread using Runnable interface

public class Demo_03 implements Runnable {

	@Override
	public void run() {
		System.out.println("run() method called :");
	}

	public static void main(String[] args) {
		Demo_03 d3 = new Demo_03();
		Thread t = new Thread(d3);
		t.start();
	}

}
