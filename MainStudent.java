package Practice1;

public class MainStudent {
	public static void main(String[]args) {
		Student s = new Student();
		
		s.setName("Ram");
		s.setMarks(80);
		
		
		System.out.println("Name: " + s.getName());
		System.out.println("Marks: " + s.getMarks());
	}

}
