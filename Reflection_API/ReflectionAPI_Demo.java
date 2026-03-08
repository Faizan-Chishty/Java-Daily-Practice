package com.Reflection_API;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class ReflectionAPI_Demo {

	public static void main(String[] args) throws ReflectiveOperationException {

		Class<?> cls = Class.forName("com.Reflection_API.ReflectionAPI_Demo_02");
//		 Field[] fields = cls.getDeclaredFields();
//		 for (Field field : fields) {
//			 System.out.println("Field Name: " + field.getName());
//			 System.out.println("Field Type: " + field.getType());
//			 // If you want to access private fields, you can set them accessible
//			 field.setAccessible(true);
//			 // You can also get the value of the field if you have an instance
//			 // For example, if you had an instance of ReflectionAPI_Demo_02:
//			 // ReflectionAPI_Demo_02 obj = new ReflectionAPI_Demo_02();
//			 // System.out.println("Field Value: " + field.get(obj));
//		 }
//		 
		Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
		for (Constructor<?> constructor : declaredConstructors) {
			System.out.println("Constructor Name: " + constructor.getName());
		}

		Method[] declaredMethods = cls.getDeclaredMethods();
		for (Method method : declaredMethods) {
			System.out.println("Method Name: " + method.getName());
		}
		Field[] declaredFields = cls.getDeclaredFields();
		for (Field field : declaredFields) {
			System.out.println("Field Name: " + field.getName());
			System.out.println("Field Type: " + field.getType());
			// If you want to access private fields, you can set them accessible
			// field.setAccessible(true);
			// You can also get the value of the field if you have an instance
			// For example, if you had an instance of ReflectionAPI_Demo_02:
			// ReflectionAPI_Demo_02 obj = new ReflectionAPI_Demo_02();
			// System.out.println("Field Value: " + field.get(obj));
		}
	}
}
