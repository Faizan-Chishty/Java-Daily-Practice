package com.MultiThreading;

//-> For Every Java program execution, JVM will create one thread by default. That thread is called as Main thread.

//Java program to create user defined thread using Thread class

public class Demo {
	public static void main(String[] args) {
		// -> By default, the name of the main thread is "main"
		System.out.println(Thread.currentThread().getName());

		// -> We can change the name of the main thread using setName() method
		Thread.currentThread().setName("Faizan");
		System.out.println(Thread.currentThread().getName());

		// -> We can also get the ID of the main thread using getId() method
		System.out.println(Thread.currentThread().getId());

		// -> We can also get the priority of the main thread using getPriority() method
		// -> By default, the priority of the main thread is 5
		System.out.println(Thread.currentThread().getPriority());

		// -> We can also set the priority of the main thread using setPriority() method
		// -> The priority of a thread can be set between 1 to 10, where 1 is the lowest
		// priority and 10 is the highest priority
		Thread.currentThread().setPriority(10);
		System.out.println(Thread.currentThread().getPriority());

		// -> We can also check if the main thread is alive or not using isAlive()
		// method
		System.out.println(Thread.currentThread().isAlive());
		// -> The main thread is always alive until the program execution is completed

		// -> We can also check if the main thread is daemon or not using isDaemon()
		// method

		System.out.println(Thread.currentThread().isDaemon());
		// -> The main thread is not a daemon thread by default

		// -> We can also check if the main thread is interrupted or not using
		// isInterrupted()
		System.out.println(Thread.currentThread().isInterrupted());
		// -> The main thread is not interrupted by default

		// -> We can also check the state of the main thread using getState() method
		System.out.println(Thread.currentThread().getState());
		// -> The state of the main thread is RUNNABLE by default

		// -> We can also check the context class loader of the main thread using
		// getContextClassLoader() method
		System.out.println(Thread.currentThread().getContextClassLoader());
		// -> The context class loader of the main thread is the class loader that
		// loaded the main class

		// -> We can also check the thread group of the main thread using
		// getThreadGroup() method
		System.out.println(Thread.currentThread().getThreadGroup());
		// -> The thread group of the main thread is the group that the main thread
		// belongs to

	}

}
