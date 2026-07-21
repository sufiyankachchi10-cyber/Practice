package encapsulation;

public class BankAccount {
	private double balance;
	public void setBalance(double balance) {
		if (balance >=0) {
			this.balance = balance;
		} else {
			System.out.println("Invalid balance!");
		}
	}
	public double getBalance() {
		return balance;
	}

}
