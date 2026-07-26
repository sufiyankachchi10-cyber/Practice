package Inheritance;

public class Teacher extends Person {
	String subject = "Java";
	
	void display() {
		System.out.println("Teacher Details:");
		System.out.println("Name   : " + name);
		System.out.println("Age    : " + age);
		System.out.println("Sabject  : " + subject);
	}

}
