package com.Oops;
// Food Delivery App Using Constructors Only

public class FoodOrder {
	// instance variable
	String name;
	String restaurantName;
	double orderAmount;
	double deliveryFee;

	// default constructor(zero parametrized construtor)
	public FoodOrder() {
		deliveryFee = 500.00;
		System.out.println("Default order is created with delivery fee $ " + deliveryFee);
	}

// patameterized constructor
	public FoodOrder(String name, String restaurantName, double orderAmount) {
		this.name = name;
		this.orderAmount = orderAmount;
		this.restaurantName = restaurantName;
		this.deliveryFee = 500.00; // default deliveryFee
		System.out.println("Order Created for " + name + " from " + restaurantName);

	}

	// constructor overloading(custom delivery feee)
	public FoodOrder(String name, String restaurantName, double orderAmount, double deliveryFee) {
		this.name = name;
		this.orderAmount = orderAmount;
		this.restaurantName = restaurantName;
		this.deliveryFee = deliveryFee;
		System.out.println("Order created with custom delivery fee " + name);

	}

	// Method to calculate total cost
	public void Display() {
		double totalcost = orderAmount + deliveryFee;
		System.out.println("Customer :" + name);
		System.out.println("Restaurant :" + restaurantName);
		System.out.println("Order Amount :" + orderAmount);
		System.out.println("Delivery Fee :" + deliveryFee);
		System.out.println("Total cost :" + totalcost);
		System.out.println("----------------------------");
	}

	public static void main(String[] args) {
		// Creating object using different constructor
		FoodOrder fd = new FoodOrder();

		// Using default constructor
		fd.name = "Azim";
		fd.restaurantName = "Kalyani Biryani Punjagutta";
		fd.orderAmount = 5000.00;
		fd.deliveryFee = 100.00;
		fd.Display();

		// Using parameterized constructor
		FoodOrder fd1 = new FoodOrder("Faizan", "Gulzar Hotel", 30.0);
		fd1.Display();

		// Using Overloaded Constructor with custom delivery fee
		FoodOrder fd2 = new FoodOrder("Faizu", " New Gulzar Hotel", 30.00, 3.0);
		fd2.Display();
	}
}
