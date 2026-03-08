package com.StreamAPI;

import java.util.Arrays;
import java.util.List;

public class MatchingOperationsDemo {

	public static void main(String[] args) {

		Persons p = new Persons("Faizan", "INDIA");
		Persons p1 = new Persons("John", "USA");
		Persons p2 = new Persons("David", "UK");

		List<Persons> names = Arrays.asList(p, p1, p2);

		boolean status = names.stream().anyMatch(n -> n.country.equals("INDIA"));
		System.out.println(status);
		
		boolean status2 = names.stream().allMatch(n-> n.name.equals("Faizan"));
		System.out.println("All persons name is Matching with Faizan :"+status2);
		
		
		boolean status3 = names.stream().noneMatch(n ->n.name.equals("Khatija"));
		System.out.println("No Person name is Khatija :"+ status3);

	}

}

class Persons {

	String name;
	String country;

	Persons(String name, String country) {
		this.name = name;
		this.country = country;

	}

}
