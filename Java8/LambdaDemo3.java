package com.Java8;

public class LambdaDemo3 {
	
	public static void main(String[] args) {
		// Using lamba creation of thread
	Runnable r=	()->{
			for(int i=0; i<=10; i++) {
				System.out.println(i);
			}
		};
		Thread t = new Thread(r);
		t.start(); // Start the thread to execute the run method
		
	}

}
