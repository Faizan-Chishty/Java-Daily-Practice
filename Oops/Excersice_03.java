package com.Oops; 
                     /// Clss & Objects

      // Take a product a class with productId,productName,productPrice
      // Create Excersice_03 class with data method to print the product data
public class Excersice_03 {

	public static void main(String[] args) {
		Excersice_03 ex = new Excersice_03();
		Product p = new Product();
		ex.data(p);

	}

	void data(Product p) {
		System.out.println(p.name);
		System.out.println(p.pid);
		System.out.println(p.price);
	}

}

class Product {
	int pid = 49;
	String name = "chishty";
	double price = 4024;
}
