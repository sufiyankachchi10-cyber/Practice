package Static;

public class Student {
	static String college = "ABC college";
	String name;
	
	Student (String name){
		this.name = name;
	}
	
	void display() {
		System.out.println(name + " - " + college);
	}
	public static void main(String[] args) {
		Student s1 = new Student("Ram");
		Student s2 = new Student("Alice");

		s1.display();
		s2.display();
	}
}