package Inheritance;

public class Student extends Person {
	String course = "Computer Scince";
	void display() {
		System.out.println("Student Details:");
		System.out.println("Name   : " + name);
		System.out.println("Age    : " + age);
		System.out.println("Course   : " + course);
	}

}
