package com.Generics;

public class Demo {

	public void display(Integer i) {
		System.out.println("Display method in Demo class : "+i);
	}

	public static void main(String[] args) {
		
		Demo demo = new Demo();
         demo.display(10); // Calling the display method with an Integer argument
	     
		//demo.display("Faizan"); // This will cause a compile-time error if uncommented
		 // Calling the display method with an Integer argument
		// You can also call it with other types if you modify the method signature
		// demo.display("Hello"); // This would cause a compile-time error if uncommented
		System.out.println("Generics Demo Completed Successfully!"); // Print a success message
		
	}

}
