package com.polymorphism;

class Shape {
    public void draw() {
        System.out.println("drawing a shape");
    }
}

class Circle extends Shape {
    @Override
    public void draw() {
        System.out.println("drawing a circle");
    }
}

class Rectangle extends Shape {
    @Override
    public void draw() {
        System.out.println("drawing a rectangle");
    }
}

public class Methodoverloading {
    public static void main(String[] args) {

        Shape s1 = new Circle();
        s1.draw();

        Shape s2 = new Rectangle();
        s2.draw();

        Shape s3 = new Circle();
        s3.draw();
    }
}