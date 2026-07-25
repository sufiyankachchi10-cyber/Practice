package Practice1;

public class Area {
	    void area(double radius) {
	        System.out.println("Area of Circle = " + (3.14 * radius * radius));
	    }

	    void area(int length, int breadth) {
	        System.out.println("Area of Rectangle = " + (length * breadth));
	    }
	    void area(int base, int height, char t) {
	        System.out.println("Area of Triangle = " + (0.5 * base * height));
	    }
}
