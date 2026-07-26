package Inheritance;

public class MainA2B2C {
	public static void main(String[]args) {
		B2 objB2 = new B2();
		System.out.println("Testing Class B2:");
		objB2.m1();
		objB2.m2();
		
		
		C objC = new C();
		System.out.println("\nTesting Class C:");
		objC.m1();
		objC.m3();
	}

}
