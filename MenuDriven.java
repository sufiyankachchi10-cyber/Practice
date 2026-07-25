package Practice1;
import java.util.Scanner;

public class MenuDriven {

		    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.println("Menu");
	        System.out.println("1. Check Even/Odd");
	        System.out.println("2. Check Prime");
	        System.out.println("3. Reverse Number");
	        System.out.print("Enter your choice: ");
	        int choice = sc.nextInt();

	        switch (choice) {
	            case 1:
	                System.out.print("Enter a number: ");
	                int num = sc.nextInt();

	                if (num % 2 == 0)
	                    System.out.println("Even Number");
	                else
	                    System.out.println("Odd Number");
	                break;

	            case 2:
	                System.out.print("Enter a number: ");
	                int n = sc.nextInt();
	                boolean prime = true;

	                if (n <= 1) {
	                    prime = false;
	                } else {
	                    for (int i = 2; i <= n / 2; i++) {
	                        if (n % i == 0) {
	                            prime = false;
	                            break;
	                        }
	                    }
	                }

	                if (prime)
	                    System.out.println("Prime Number");
	                else
	                    System.out.println("Not a Prime Number");
	                break;

	            case 3:
	                System.out.print("Enter a number: ");
	                int number = sc.nextInt();
	                int reverse = 0;

	                while (number != 0) {
	                    int digit = number % 10;
	                    reverse = reverse * 10 + digit;
	                    number = number / 10;
	                }

	                System.out.println("Reversed Number = " + reverse);
	                break;

	            default:
	                System.out.println("Invalid Choice");
	        }

	        sc.close();
	    }
	}
