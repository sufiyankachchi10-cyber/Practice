package polymorphism;

public class Temperature {
	    void convert(double celsius) {
	        double fahrenheit = (celsius * 9 / 5) + 32;
	        System.out.println(celsius + " Celsius = " + fahrenheit + " Fahrenheit");
	    }

	    void convert(float fahrenheit) {
	        double celsius = (fahrenheit - 32) * 5 / 9;
	        System.out.println(fahrenheit + " Fahrenheit = " + celsius + " Celsius");
	    }
}