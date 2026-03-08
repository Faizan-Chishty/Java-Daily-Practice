package com.Enum;

// Enum introduction in Java 1.5v
// Enums are a special Data Type in Java that allows you to define a set of named constants.
// To declare an enum, use the `enum` keyword followed by the name of the enum.
// Ennum stands for "enumeration" and is used to define a collection of constants.
public class Demo {

	enum Day {
		SUNDAY, MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY
	}

	// Enum constants are implicitly public, static, and final.
	enum Color {
		RED, GREEN, BLUE, YELLOW, ORANGE, PURPLE
	}
	// Enum constants are implicitly public, static, and final.
	// They are also instances of the enum type.

	public static void main(String[] args) {
		// Using the Course enum defined in another file
		Course course = Course.COREJAVA;
		System.out.println("Selected course: " + course);
		System.out.println("-----------------------------");
		// Course.values() returns an array of all enum constants in the order they are declared.
		for (Course c : Course.values()) {
			System.out.println(c);
		}
		System.out.println("-----------------------------");
		// Accessing enum constants
		Day today = Day.MONDAY;
		System.out.println("Today is: " + today);
		System.out.println("-----------------------------");
		Color favoriteColor = Color.BLUE;
		System.out.println("My favorite color is: " + favoriteColor);
		System.out.println("-----------------------------");
		// Looping through enum constants
		System.out.println("Days of the week:");
		for (Day day : Day.values()) {
			System.out.println(day);
		}
		System.out.println("-----------------------------");
		System.out.println("Colors:");
		for (Color color : Color.values()) {
			System.out.println(color);
		}

	}

}
