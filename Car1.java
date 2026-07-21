package encapsulation;

public class Car1 {
	private String Name;
	private String coulor;
	private double price;
	
	public void setName(String name) {
		this.Name = name;
	}
	public void setcoulor(String coulor) {
		this.coulor = coulor;
	}
	public void setprice(double price) {
		this.price = price;
	}
	public String getName() {
		return Name;
	}
	public String getcoulor() {
		return coulor;
	}
	public double getprice() {
		return price;
	}
}
