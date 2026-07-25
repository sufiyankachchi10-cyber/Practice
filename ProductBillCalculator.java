package Practice1;

import java.util.Scanner;

public class ProductBillCalculator {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter product name: ");
	        String productName = sc.nextLine();

	        System.out.print("Enter quantity: ");
	        int quantity = sc.nextInt();

	        System.out.print("Enter price per unit: ");
	        double price = sc.nextDouble();

	  
	        double totalBill = quantity * price;
	        int discountApplied = (totalBill > 5000) ? 1 : 0;

	        double finalAmount = 0.0;
	        double discountAmount = 0.0;
	        switch (discountApplied) {
	            case 1:
	                discountAmount = totalBill * 0.10; // 10% discount
	                finalAmount = totalBill - discountAmount;
	                break;
	            case 0:
	                finalAmount = totalBill;
	                break;
	        }
	        System.out.println("\n--- Final Bill ---");
	        System.out.println("Product Name : " + productName);
	        System.out.println("Quantity     : " + quantity);
	        System.out.println("Price/Unit   : " + price);
	        System.out.println("Total Bill   : " + totalBill);

	        switch (discountApplied) {
	            case 1:
	                System.out.println("Discount (10%): -" + discountAmount);
	                break;
	            case 0:
	                System.out.println("Discount     : No discount applied");
	                break;
	        }

	        System.out.printf("Final Amount : %.2f\n", finalAmount);

	        sc.close();
	    }
	}