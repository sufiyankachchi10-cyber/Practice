package Practice1;

import java.util.Scanner;

public class Calculator {
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);

	        System.out.print("Enter first number: ");
	        double num1 = scanner.nextDouble();

	        System.out.print("Enter operator (+, -, *, /): ");
	        char op = scanner.next().charAt(0);

	        System.out.print("Enter second number: ");
	        double num2 = scanner.nextDouble();

	        switch (op) {
	            case '+':
	                System.out.println("Result: " + (num1 + num2));
	                break;

	            case '-':
	                System.out.println("Result: " + (num1 - num2));
	                break;

	            case '*':
	                System.out.println("Result: " + (num1 * num2));
	                break;

	            case '/':
	                if (num2 != 0) {
	                    System.out.println("Result: " + (num1 / num2));
	                } else {
	                    System.out.println("Error: Division by zero is undefined!");
	                }
	                break;

	            default:
	                System.out.println("Error: Invalid operator!");
	                break;
	        }

	        scanner.close();
	    }
	}