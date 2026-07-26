package Inheritance;

public class Shape {
	String type;

	public Shape(String type) {
	   
		this.type = type;
	}
	
	public void display() {
		System.out.println("Shape type: " + type);
	}

}
