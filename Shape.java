package polymorphism;

public class Shape {
	void area() {
        System.out.println("Calculating Area");
    }
}

class Circle extends Shape {
    @Override
    void area() {
        double r = 5;
        double result = 3.14 * r * r;
        System.out.println("Area of Circle = " + result);
    }
}

class Rectangle extends Shape {
    @Override
    void area() {
        int length = 10, breadth = 5;
        int result = length * breadth;
        System.out.println("Area of Rectangle = " + result);
    }
}