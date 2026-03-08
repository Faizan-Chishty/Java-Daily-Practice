package com.MultiThreading;

//Java Program on Thread Sleep

public class Demo_04 implements Runnable {
	@Override
	public void run() {
		System.out.println(" run () method Started ..");
		
		try {
			Thread.sleep(10000); // blocked state
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("run () method Ended ...");
	}
	public static void main(String[] args) {
		Demo_04 d4=new Demo_04();
		Thread t =new Thread(d4);// new State
		t.start(); // runnable state
	}
}
