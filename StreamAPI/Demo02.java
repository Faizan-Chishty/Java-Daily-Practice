package com.StreamAPI;

import java.util.Arrays;
import java.util.List;
// This example demonstrates how to filter a stream of strings based on a condition.

public class Demo02 {
	
	public static void main(String[] args) {
		
		List<String> names = Arrays.asList("Faizan","Maula Ali","Hazarat Umar","Haidar","KhalidBinWalid");
		
		names.stream().filter(name -> name.startsWith("H")).forEach(name -> System.out.println(name)); // Hazarat Umar, Haidar, KhalidBinWalid
	}

}
