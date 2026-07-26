package Inheritance;

public class Circle extends Shape {
	public Circle() {
			
		super("Circle");
	}

	@Override	
	 public void display() {
	System.out.println("This is a " + type);
	}
}
