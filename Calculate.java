package polymorphism;

public class Calculate {
	    void calculate(int num) {
	        System.out.println("Square of " + num + " = " + (num * num));
	    }
	    void calculate(double num) {
	        System.out.println("Cube of " + num + " = " + (num * num * num));
	    }
}