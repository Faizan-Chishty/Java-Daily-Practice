package com.Collections;

import java.io.FileInputStream;
import java.util.Properties;

// Properties class is a subclass of Hashtable that represents a persistent set of properties.

// It is used to maintain a list of values in the form of key-value pairs, where both keys and values are strings.

// Properties is commonly used for configuration settings and can be loaded from or saved to a stream.

public class PropertiesClassDemo {

	public static void main(String[] args) throws Exception {

		FileInputStream fis = new FileInputStream("propertiesclassdemo.properties"); // Load properties from a file

		Properties properties = new Properties(); // Create a Properties instance

		properties.load(fis); // Load properties from the file input stream

		System.out.println("Properties: " + properties); // Print the loaded properties

		fis.close(); // Close the file input stream

	}

}
