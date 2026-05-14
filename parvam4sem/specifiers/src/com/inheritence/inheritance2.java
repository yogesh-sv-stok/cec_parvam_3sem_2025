package com.inheritence;

class person{
	String name;

	public person(String name) {
		super();
		this.name = name;
	}
	public void display() {
		System.out.println("the person Name:"+name);
		
	}
}
class employee extends person{
	int salary;

	public employee(String name, int salary) {
		super(name);
		this.salary = salary;
	}
	public void display() {
		super.display();
		System.out.println("the employee salary is:"+salary);
	}
}
class pavan extends employee{
	int age;

	public pavan(String name, int salary, int age) {
		super(name, salary);
		this.age = age;
	}
	public void display() {
		super.display();
		System.out.println("the yogi age is:"+age);
	}
}

public class inheritance2 {
	public static void main(String[] args) {
		pavan p = new pavan("yogi",1234,21);
		p.display();
	}

}
