package com.StreamAPI;

import java.util.Arrays;
import java.util.List;

// This example demonstrates how to filter a stream of integers and print the filtered results.

// **Filter Operation**: The `filter` method is used to select elements that match a given condition.

public class Demo {

	public static void main(String[] args) {

		List<Integer> asList = Arrays.asList(23, 45, 65, 76, 12, 34, 11, 2, 10);

//		Stream<Integer> stream = asList.stream();
//		Stream<Integer> filter = stream.filter(n -> n > 20);
//
//		// Using forEach to print each element in the filtered stream
//		filter.forEach(n -> System.out.println(n)); // 23, 45, 65, 76, 34, 11
		
//Better way to write the above code using method chaining
		asList.stream().filter(n -> n > 20).forEach(n -> System.out.println(n)); // 23, 45, 65, 76, 34, 11
			
		
	}

}
