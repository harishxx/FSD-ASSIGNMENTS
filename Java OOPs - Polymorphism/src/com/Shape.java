package com;

public class Shape {
	void draw() {
		 System.out.println("Drawing Shape");
	}
}
class Circle extends Shape {
	void draw() {
        System.out.println("Drawing Circle");
	}
}
class Rectangle extends Shape
{
    void draw(){
        System.out.println("Drawing Rectangle");
    }
}

