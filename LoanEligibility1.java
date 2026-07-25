package Practice1;

import java.util.Scanner;

public class LoanEligibility1 {
	public static void main(String[]args) {
     Scanner sc = new Scanner(System.in);
     
     System.out.println("Enter salary: ");
     int salary = sc.nextInt();
     
     System.out.println("Enter age: ");
     int age = sc.nextInt();
     
     if(salary > 25000 && age >= 21 && age <= 60) {
    	 System.out.println("Eligible");
     }else {
    	 System.out.println("Not Eligible");
     }
     sc.close();
	}
     
}
