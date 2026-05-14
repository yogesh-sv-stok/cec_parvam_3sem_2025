package com.abstraction;


abstract class Shape{
	
	public String color;
	public void displayColor() {
		System.out.println("color:"+color);
	}
	
	public abstract double calculateArea();
	
	public abstract void draw();
	
}
 class Circle extends Shape{
	 
	 double radius;
	 public Circle(double radius) {
		 super();
		 this.radius = radius;
	 }
	 
	public  double calculateArea() {
		return 3.14*radius*radius;
	}

	@Override
	public void draw() {
		System.out.println("drawing a circle of radius:"+radius);
		
	}
	
}
class Rectangle extends Shape{
	double length;
	double width;
	
	public Rectangle(double length,double width) {
		super();
		this.length = length;
		this.width = width;
		
	}

	@Override
	public double calculateArea() {
		// TODO Auto-generated method stub
		return length*width;
	}

	@Override
	public void draw() {
		System.out.println("drawing a rectangle of width:"+width+"and length:"+length);
		
	}
	
}

public class Abstraction {
	public static void main(String[] args) {
		circle c = new Circle(23);
		System.out.println( c.calculateArea());
		c.draw();
		circle r = new Rectangle(23, 30);
		System.out.println( r.calculateArea());
		r.draw();
		
	}

}
