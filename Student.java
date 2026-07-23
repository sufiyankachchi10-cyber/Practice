package polymorphism;

public class Student {

	    int id;
	    String name;
	    Student() {
	        id = 0;
	        name = "Unknown";
	    }
	    Student(int id) {
	        this.id = id;
	        name = "Unknown";
	    }
	    Student(int id, String name) {
	        this.id = id;
	        this.name = name;
	    }

	    void display() {
	        System.out.println("ID: " + id + ", Name: " + name);
	    }
	}