 package com.inheritence;

class Vechile{
	String name;
	String brand;
	
	
	public Vechile(String name, String brand) {
		super();
		this.name = name;
		this.brand = brand;
	}


	public void display() {
		System.out.println("Name:"+name);
		System.out.println("Brand:"+brand);
	}
	
}
class car extends Vechile{
	int noWheels;

	public car(String name, String brand, int noWheels) {
		super(name, brand);
		this.noWheels = noWheels;
	}
	public void display() {
		super.display();
		System.out.println("NoWheels:"+noWheels);
	}
	
}

public class inheritence {
	public static void main(String[] args) {
		car c = new car("tesla","ASDFG",4);
		c.display();
	}

}

