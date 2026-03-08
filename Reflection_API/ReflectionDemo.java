package com.Reflection_API;

import java.lang.reflect.Field;

public class ReflectionDemo {

	public static void main(String[] args) throws Exception {
		Student s = new Student();

		// Print original name
		System.out.println("Before Reflection: " + s.getName());

		// Access private field using Reflection
		Field nameField = Student.class.getDeclaredField("name");
		nameField.setAccessible(true); // Bypass private access

		// Modify the value
		nameField.set(s, "FullStackDev");

		// Print modified name
		System.out.println("After Reflection: " + s.getName());

	}

}
