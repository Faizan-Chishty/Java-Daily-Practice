package com.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CollectorsOperationDemo {

	public static void main(String[] args) {

		Personn p1 = new Personn("Faizan", "Bhoom");
		Personn p2 = new Personn("Taiba", "Mumbai");

		List<Personn> names = Arrays.asList(p1, p2);

		names.stream().filter(n -> n.name.equals("Faizan")).collect(Collectors.toList())
				.forEach(n -> System.out.println(n));
	}

}

class Personn {

	String name;
	String city;

	Personn(String name, String city) {
		this.city = city;
		this.name = name;
		
		
	}

	@Override
	public String toString() {
		return "Person [name=" + name + ", city=" + city + "]";
	}
}
