package Practice1;

public class ArmstrongNumber {
	public static boolean isArmstrongNumber(int num) {
		int original = num;
		int sum = 0;
		
		while(num>0){
			int digit = num % 10;
			sum +=digit * digit * digit;
			num /=10;
		}
		return sum == original;
	}
	public static void main(String[]args) {
		int number = 153;
		if (isArmstrongNumber(number)) {
			System.out.println(number + " is an Armstron number.");
		}else {
			System.out.println(number + "is not an Armstrong number.");
		}
	}

}
