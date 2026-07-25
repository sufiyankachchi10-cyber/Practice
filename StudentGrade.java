package Practice1;

import java.util.Scanner;

public class StudentGrade {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter student nam: ");
		String name = sc.nextLine();
		System.out.println("Enter marks for subject 1: ");
		int m1 = sc.nextInt();
		System.out.println("Enter marks for subject 2: ");
		int m2 = sc.nextInt();
		System.out.println("Enter marks for subject 3:" );
		int m3 = sc.nextInt();
		double average = (m1 + m2 + m3) / 3.0;
		char grade;
		if (average > 75) {
		grade = 'A';	
		}else if (average >= 60) {
			grade = 'B';
		}else if (average >= 40) {
			grade = 'C';
		}else {
			grade = 'F'; //fail
		}
		System.out.println("\nStudent Name:" + name);
		System.out.println("Average: " + average);
		System.out.println("Grade: " + grade);
		sc.close();
	}

}
