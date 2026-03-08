package com.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class FlatMapDemo {

	public static void main(String[] args) {

		List<String> javacourses = Arrays.asList("Core java", "Adv Java", "spring boot");

		List<String> uicourses = Arrays.asList("hmtl", "css", "js", "bs");

		List<List<String>> courses = Arrays.asList(javacourses, uicourses);

		Stream<Object> fms = courses.stream().flatMap(s -> s.stream());
		fms.forEach(c -> System.out.println(c));
	}

}
