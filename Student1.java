package polymorphism;

public class Student1 {
	    void details(String name) {
	        System.out.println("Name: " + name);
	    }
	    void details(String name, int age) {
	        System.out.println("Name: " + name);
	        System.out.println("Age: " + age);
	    }
}