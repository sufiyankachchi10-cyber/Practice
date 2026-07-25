package Practice1;

public class ElectricityBill {
	public static int calculateElectricityBill(int units) {
		int bill;
		if (units <= 100) {
			bill = units * 5;
		}else if (units <=200) {
			bill = (100*5) + ((units - 100) *7);
		}else {
			bill = (100*5) + (100*7) + ((units - 200) * 10);
		}
		return bill;
	}
	   public static void main(String[]args) {
		   int units = 250;
		   System.out.println("Total Bill = $" + calculateElectricityBill(units));
	   }

}
