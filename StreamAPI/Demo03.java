package com.StreamAPI;
// This example demonstrates how to filter a stream of objects based on multiple conditions.
import java.util.stream.Stream;

public class Demo03 {

	public static void main(String[] args) {
		Person person1 = new Person("Alice", 30);
		Person person2 = new Person("Bob", 25);
		Person person3 = new Person("Charlie", 35);
		Person person4 = new Person("Diana", 28);
		Person person5 = new Person("Ethan", 22);
		Person person6 = new Person("Fiona", 40);
		Person person7 = new Person("George", 20);
		Person person8 = new Person("Hannah", 32);
		Person person9 = new Person("Ian", 29);
		Person person10 = new Person("Jack", 31);

		Stream.of(person1, person2, person3, person4, person5, person6, person7, person8, person9, person10)
		.filter(person -> person.age > 30 && person.name.startsWith("F")).forEach(person -> System.out.println(person));

	}

}

class Person {
	 String name;
	 int age;

	public Person(String name, int age) {
		this.name = name;
		this.age = age;
	}

	public String toString() {
		return "Person{name='" + name + "', age=" + age + '}';
	}
}