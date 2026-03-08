package com.StreamAPI;

import java.util.Arrays;
import java.util.List;

// This class is a placeholder for mapping operations in the Stream API.
// Mapping operations are used to transform elements in a stream.
// 
public class MappingOperation {

	public static void main(String[] args) {

		List<String> names = Arrays.asList("Faizan", "Maula Ali", "Hazarat Umar", "Haidar", "KhalidBinWalid");
		// Using map to transform each name to UPPERCASE

		names.stream().map(name -> name.toUpperCase()).forEach(name -> System.out.println(name)); // FAIZAN, MAULA ALI,
																									// HAZARAT UMAR,//
																									// HAIDAR,//
																									// KHALIDBINWALID

		// Using map to transform each name to its length
		names.stream().mapToInt(name -> name.length()).forEach(length -> System.out.println(length)); // 6, 9, 12, 6, 13
	}

}
