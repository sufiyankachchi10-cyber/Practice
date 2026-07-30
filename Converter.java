package Static;

public class Converter {
	static double kmToMeters(double km) {
		return km * 1000;
		
	}
	public static void main(String[] args) {
		System.out.println(Converter.kmToMeters(6));
	}

}
