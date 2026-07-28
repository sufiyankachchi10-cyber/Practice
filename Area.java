package polymorphism1;

public class Area {
	void calculate(int side) {
	 System.out.println("Square Area: " + (side * side));
	 
	}
	
	void calculate(float radius) {
		System.out.println("Circle Area: " + (3.14 * radius * radius));
		
	}
}
