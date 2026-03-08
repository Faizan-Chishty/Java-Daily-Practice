package com.MultiThreading;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
// ExecutorService_01.java
// This class demonstrates the use of ExecutorService in Java for managing threads.
// It is a placeholder for future implementation and does not contain any functionality yet.

public class ExecutorService_01 implements Callable {
	public Object call() throws Exception {
		System.out.println("Executing task in ExecutorService");
		return "Hiii"; // Placeholder return value
	}

	public static void main(String[] args) throws Exception {
		ExecutorService_01 ex = new ExecutorService_01();
		ExecutorService executorService = Executors.newFixedThreadPool(10);

		for (int i = 0; i < 15; i++) {
			
			
			 Future submit=executorService.submit(ex); // Submit the task to the executor service
			 System.out.println( submit.get().toString()); // Print the Future object returned by submit
		}

		executorService.shutdown(); // Shutdown the executor service after task completion
	}

}
