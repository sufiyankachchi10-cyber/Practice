package polymorphism;

public class Mainp {
	    public static void main(String[] args) {
	        System.out.println("Main method with String[] parameter");

	        main(100);
	        main("Java");
	    }
	    public static void main(int num) {
	        System.out.println("Main method with int parameter: " + num);
	    }

	    public static void main(String name) {
	        System.out.println("Main method with String parameter: " + name);
	    }
	}
