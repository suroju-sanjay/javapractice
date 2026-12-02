package com.corejava;

public class shapes {
	void area() {

	}

	public static void main(String[] args) {
		System.out.println("main method called");
		System.out.println("square method called");
		Square s = new Square();
		s.area();
		System.out.println("circle method called");
		circle c = new circle();
		c.area();
		System.out.println("rectangle method called");
		Rectangle R = new Rectangle();
		R.area();
		System.out.println("triangle method called");
		Triangle t = new Triangle();
		t.area();
	}
}
class Triangle extends shapes{
	double base=5;
	double height=8;
	@override
	void area() {
		double result=0.5*base*height;
		System.out.println("area of triangle "+result);
	}
}
class circle extends shapes {
	double radius = 5;
	@override
	void area() {
		double result = 3.14 * radius * radius;
		System.out.println("area of circle " + result);
	}
}
class Rectangle extends shapes {
	double length = 10;
	double wedth = 5;

	@override
	void area() {
		double result = length * wedth;
		System.out.println("area of rectangle " + result);
	}
}

class Square extends shapes {
	double side = 5;

	@override
	void area() {
		double result = side * side;
		System.out.println("area of square " + result);
	}
}
