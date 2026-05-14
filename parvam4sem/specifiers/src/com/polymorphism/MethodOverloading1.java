package com.polymorphism;

class calculation{
	public int add(int a, int b) {
		return a+b;
	}
	
		public int add(int a, int b, int c) {
			return a+b+c;
		}
		
			public double add(double a, double b) {
				return a+b;
			}
}


public class MethodOverloading1 {
	public static void main(String[] args) {
		calculation c =new calculation();
		int res = c.add(10,20);
		System.out.println("res: "+res);
		int res1 = c.add(20,  20, 20);
		System.out.println("res: "+res);
		int res3 = c.add(20.4,  20.45);
		System.out.println("res3: "+res3);
	}

}
