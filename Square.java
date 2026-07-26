package Inheritance;

public class Square extends Circle {
	    public Square (){
		type = "Square";
	}
	@Override
	   public void display() {
		System.out.println("This is a " + type);
	}

}
