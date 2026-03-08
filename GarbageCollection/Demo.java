package com.GarbageCollection;

public class Demo {

	public static void main(String[] args) throws Throwable {
		Demo d = new Demo();
		d = null; // Dereference the object to make it eligible for garbage collection
		System.gc();
		System.out.println("Garbage collection requested.");

	}

	protected void finalize() throws Throwable {
		System.out.println("Object is being garbage collected.");
	}

}
